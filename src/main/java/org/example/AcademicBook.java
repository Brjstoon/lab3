package org.example;

import java.util.List;
import java.util.ArrayList;

public class AcademicBook extends Book{
    private String subject;

    public AcademicBook() {
    }

    public AcademicBook(String subject) {
        this.subject = subject;
    }

    public AcademicBook(List<Review> reviews, int stock, String subject) {
        super(reviews, stock);
        this.subject = subject;
    }

    public AcademicBook(String title, String auteur, String ISBN, double price, int stock, List<Review> reviews, String subject) {
        super(title, auteur, ISBN, price, stock, reviews);
        this.subject = subject;
    }
    public AcademicBook(String title, String auteur, String ISBN, double price, int stock, String subject) {
        super(title, auteur, ISBN, price, stock, new ArrayList<>());
        this.subject = subject;
    }


    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getMediaType() {
        return isBestseller() ? "Bestselling AcademicBook" : "AcademicBook";
    }


    public String toString() {
        return super.toString() + " | Subject: " + subject;
    }

}
