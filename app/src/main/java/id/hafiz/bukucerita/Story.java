package id.hafiz.bukucerita;

import java.io.Serializable;

public class Story implements Serializable {
    private String title;
    private String author;
    private String duration;
    private String content;
    private int imageResId; // Diganti dari colorResId ke imageResId

    public Story(String title, String author, String duration, String content, int imageResId) {
        this.title = title;
        this.author = author;
        this.duration = duration;
        this.content = content;
        this.imageResId = imageResId;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getDuration() { return duration; }
    public String getContent() { return content; }
    public int getImageResId() { return imageResId; }
}