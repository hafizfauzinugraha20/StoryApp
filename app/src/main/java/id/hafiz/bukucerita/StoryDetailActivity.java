package id.hafiz.bukucerita;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.Locale;

public class StoryDetailActivity extends AppCompatActivity implements TextToSpeech.OnInitListener {

    private TextToSpeech tts;
    private FloatingActionButton btnPlayPause;
    private Button btnSpeed, btnStop;
    private boolean isPlaying = false;
    private float speechRate = 1.0f;
    private Story currentStory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_story_detail);

        // Init UI
        ImageView btnBack = findViewById(R.id.btnBack);
        TextView tvTitle = findViewById(R.id.tvDetailTitle);
        TextView tvAuthor = findViewById(R.id.tvDetailAuthor);
        TextView tvContent = findViewById(R.id.tvDetailContent);
        ImageView imgCover = findViewById(R.id.imgDetailCover); // Ganti ke ImageView

        btnPlayPause = findViewById(R.id.btnPlayPause);
        btnSpeed = findViewById(R.id.btnSpeed);
        btnStop = findViewById(R.id.btnStop);

        // Get Data
        currentStory = (Story) getIntent().getSerializableExtra("STORY_DATA");
        if (currentStory != null) {
            tvTitle.setText(currentStory.getTitle());
            tvAuthor.setText(currentStory.getAuthor());
            tvContent.setText(currentStory.getContent());
            // Set Image
            imgCover.setImageResource(currentStory.getImageResId());
        }

        // Init TTS
        tts = new TextToSpeech(this, this);

        // Listeners
        btnBack.setOnClickListener(v -> finish());

        btnPlayPause.setOnClickListener(v -> {
            if (isPlaying) {
                stopStory();
            } else {
                playStory();
            }
        });

        btnStop.setOnClickListener(v -> stopStory());

        btnSpeed.setOnClickListener(v -> {
            if (speechRate == 1.0f) speechRate = 1.5f;
            else if (speechRate == 1.5f) speechRate = 0.8f;
            else speechRate = 1.0f;

            btnSpeed.setText(speechRate + "x");

            if (isPlaying) {
                stopStory();
                playStory();
            }
        });
    }

    @Override
    public void onInit(int status) {
        if (status == TextToSpeech.SUCCESS) {
            int result = tts.setLanguage(new Locale("id", "ID"));
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Toast.makeText(this, "Bahasa Indonesia belum terinstal di pengaturan TTS HP anda.", Toast.LENGTH_SHORT).show();
                tts.setLanguage(Locale.US);
            }

            tts.setOnUtteranceProgressListener(new UtteranceProgressListener() {
                @Override
                public void onStart(String utteranceId) {}

                @Override
                public void onDone(String utteranceId) {
                    runOnUiThread(() -> {
                        isPlaying = false;
                        updatePlayButton();
                    });
                }

                @Override
                public void onError(String utteranceId) {}
            });

        } else {
            Log.e("TTS", "Inisialisasi Gagal!");
        }
    }

    private void playStory() {
        if (currentStory == null) return;
        tts.setSpeechRate(speechRate);
        Bundle params = new Bundle();
        params.putString(TextToSpeech.Engine.KEY_PARAM_UTTERANCE_ID, "StoryID");
        tts.speak(currentStory.getContent(), TextToSpeech.QUEUE_FLUSH, params, "StoryID");
        isPlaying = true;
        updatePlayButton();
    }

    private void stopStory() {
        if (tts != null) tts.stop();
        isPlaying = false;
        updatePlayButton();
    }

    private void updatePlayButton() {
        if (isPlaying) {
            btnPlayPause.setImageResource(android.R.drawable.ic_media_pause);
        } else {
            btnPlayPause.setImageResource(android.R.drawable.ic_media_play);
        }
    }

    @Override
    protected void onDestroy() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }
}