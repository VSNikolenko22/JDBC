package com.example.tanzel.model;

public class Song {
    private Long id;
    private String title;
    private String performer;
    private String genre;
    private int durationSeconds;

    public Song() {
    }

    public Song(Long id, String title, String performer, String genre, int durationSeconds) {
        this.id = id;
        this.title = title;
        this.performer = performer;
        this.genre = genre;
        this.durationSeconds = durationSeconds;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getPerformer() { return performer; }
    public void setPerformer(String performer) { this.performer = performer; }
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    public int getDurationSeconds() { return durationSeconds; }
    public void setDurationSeconds(int durationSeconds) { this.durationSeconds = durationSeconds; }

    @Override
    public String toString() {
        return "Song{id=%d, title='%s', performer='%s', genre='%s', durationSeconds=%d}"
                .formatted(id, title, performer, genre, durationSeconds);
    }
}
