package id.hafiz.bukucerita;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvStories;
    private StoryAdapter adapter;
    private List<Story> storyList;
    private Button btnShare, btnReview;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Init Views
        rvStories = findViewById(R.id.rvStories);
        btnShare = findViewById(R.id.btnShareApp);
        btnReview = findViewById(R.id.btnReviewApp);

        storyList = new ArrayList<>();

        // Load Data
        loadStories();

        // Setup RecyclerView
        adapter = new StoryAdapter(this, storyList);
        rvStories.setLayoutManager(new GridLayoutManager(this, 2));
        rvStories.setAdapter(adapter);

        // --- BARU: Event Listeners ---

        // 1. Logika Tombol Share
        btnShare.setOnClickListener(v -> {
            try {
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Aplikasi Buku Cerita");
                String shareMessage = "\nAyo dengarkan cerita rakyat Indonesia di aplikasi ini!\n\n";
                // Link Play Store (otomatis menggunakan ID paket aplikasi ini)
                shareMessage = shareMessage + "https://play.google.com/store/apps/details?id=" + BuildConfig.APPLICATION_ID + "\n\n";
                shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
                startActivity(Intent.createChooser(shareIntent, "Bagikan lewat"));
            } catch(Exception e) {
                Toast.makeText(MainActivity.this, "Gagal membagikan", Toast.LENGTH_SHORT).show();
            }
        });

        // 2. Logika Tombol Review
        btnReview.setOnClickListener(v -> {
            // Membuka halaman aplikasi di Play Store
            Uri uri = Uri.parse("market://details?id=" + getPackageName());
            Intent goToMarket = new Intent(Intent.ACTION_VIEW, uri);

            // Tambahkan flag agar ketika user kembali, tidak kembali ke Play Store
            goToMarket.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY |
                    Intent.FLAG_ACTIVITY_NEW_DOCUMENT |
                    Intent.FLAG_ACTIVITY_MULTIPLE_TASK);

            try {
                startActivity(goToMarket);
            } catch (android.content.ActivityNotFoundException e) {
                // Jika user tidak punya Play Store, buka via Browser
                startActivity(new Intent(Intent.ACTION_VIEW,
                        Uri.parse("http://play.google.com/store/apps/details?id=" + getPackageName())));
            }
        });
    }

    private void loadStories() {
        // Data Dummy (Pastikan anda memiliki gambar di folder drawable)
        storyList.add(new Story(
                "Kancil & Buaya",
                "Fabel Nusantara",
                "3 min",
                "Pada suatu hari, Kancil sedang berjalan-jalan di pinggir hutan. Tiba-tiba, ia merasa sangat lapar. Ia melihat ada banyak buah-buahan segar di seberang sungai. Namun, arus sungai itu sangat deras dan penuh dengan buaya yang lapar. Kancil pun berpikir keras mencari cara untuk menyeberang. 'Hai Buaya!' teriak Kancil. Seekor buaya besar muncul.",
                R.drawable.kancil
        ));

        storyList.add(new Story(
                "Malin Kundang",
                "Sumatera Barat",
                "5 min",
                "Dahulu kala, di sebuah desa nelayan Pantai Air Manis, hiduplah seorang janda bernama Mande Rubayah dan anaknya, Malin Kundang. Malin sangat disayang ibunya. Saat dewasa, Malin izin merantau untuk mengubah nasib. Namun, saat ia sukses, ia malu mengakui ibunya.",
                R.drawable.malin_kundang
        ));

        storyList.add(new Story(
                "Timun Mas",
                "Jawa Tengah",
                "4 min",
                "Mbok Srini adalah seorang janda yang menginginkan anak. Ia mendatangi Raksasa Buto Ijo yang memberinya biji mentimun ajaib. Dari timun emas yang tumbuh, lahirlah bayi perempuan cantik bernama Timun Mas.",
                R.drawable.timun_mas
        ));

        storyList.add(new Story(
                "Bawang Merah",
                "Riau",
                "6 min",
                "Bawang Putih adalah gadis baik hati yang tinggal bersama ibu tiri dan kakak tirinya, Bawang Merah, yang jahat. Bawang Putih diperlakukan seperti pembantu. Suatu hari, selendang ibu tirinya hanyut di sungai.",
                R.drawable.bawang_merah_bawang_putih
        ));
    }
}