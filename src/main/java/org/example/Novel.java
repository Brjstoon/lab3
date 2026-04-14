package org.example;

import java.util.ArrayList;

public class Novel extends Book{

    private String genre;


    public Novel() {
    }

    public Novel(String genre) {
        this.genre = genre;
    }
    public Novel(String title, String auteur, String ISBN, double price, int stock, String genre) {
        super(title, auteur, ISBN, price, stock, new ArrayList<>());
        this.genre = genre;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public String toString() {
        return "Novel{" +
                "genre='" + genre + '\'' +
                '}';
    }
}