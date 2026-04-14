package org.example;

import java.util.ArrayList;
import java.util.List;

public class Movie extends Media{
    private int duration;

    public Movie() {
    }

    public Movie(int duration) {
        this.duration = duration;
    }

    public Movie(String title, String auteur, String ISBN, double price, int duration) {
        super(title, auteur, ISBN, price);
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void watch(User user) {
        user.getPurchaseMediaList().add(this);
        System.out.println(user.getUserName() + " is watching \"" + getTitle() + "\" (" + duration + " min).");
    }

    public List<Movie> recommendSimilarMovies(List<Movie> movieCatalog) {
        List<Movie> recommendations = new ArrayList<>();
        for (Movie m : movieCatalog) {
            if (m != this && m.getAuteur().equalsIgnoreCase(this.getAuteur())) {
                recommendations.add(m);
            }
        }
        return recommendations;
    }

    public String getMediaType() {
        return duration >= 120 ? "Long Movie" : "Movie";
    }

    @Override
    public String toString() {
        return "Movie{" +
                "duration=" + duration +
                '}';
    }
}
