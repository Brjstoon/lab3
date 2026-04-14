package org.example;

import java.util.ArrayList;
import java.util.List;

public class Music extends Media{

    private String artist;

    public Music() {
    }

    public Music(String artist) {
        this.artist = artist;
    }

    public Music(String title, String auteur, String ISBN, double price, String artist) {
        super(title, auteur, ISBN, price);
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }
    public void listen(User user) {
        user.getPurchaseMediaList().add(this);
        System.out.println(user.getUserName() + " is listening to \"" + getTitle() + "\" by " + artist + ".");
    }
    public List<Music> generatePlaylist(List<Music> musicCatalog) {
        List<Music> playlist = new ArrayList<>();
        for (Music m : musicCatalog) {
            if (m != this && m.getAuteur().equalsIgnoreCase(this.getAuteur())) {
                playlist.add(m);
            }
        }
        return playlist;
    }

    @Override
    public String toString() {
        return "Music{" + "artist='" + artist + '\'' + '}';
    }
}
