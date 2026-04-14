package org.example;

import java.util.ArrayList;
import java.util.List;

public class Book extends Media{
    private int stock;
    private List<Review> reviews;


    public Book() {
    }

    public Book(List<Review> reviews, int stock) {
        this.reviews = new ArrayList<>();
        this.stock = stock;
    }

    public Book(String title, String auteur, String ISBN, double price, int stock) {
        super(title, auteur, ISBN, price);
        this.stock = stock;
        this.reviews = new ArrayList<>();
    }

    public Book(String title, String autuer, String ISBN, double price, int stock, List<Review> reviews) {
        super(title, autuer, ISBN, price);
        this.stock = stock;
        this.reviews = new ArrayList<>();
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }
    public void addReview(Review review){
        reviews.add(review);
        System.out.println("Review added by " + review.getUserName() + " for \"" + getTitle() + "\".");
    }

    public double getAverageRating(){
        if (reviews.isEmpty()) return 0.0;
        double sum = 0;
        for (Review r : reviews) sum += r.getRating();
        return sum / reviews.size();
    }
    public void purchase(User user) {
        if (stock <= 0) {
            System.out.println("\"" + getTitle() + "\" is out of stock.");
            return;
        }
        stock--;
        user.getPurchaseMediaList().add(this);
        System.out.println(user.getUserName() + " purchased \"" + getTitle() + "\". Stock left: " + stock);
    }
    public boolean isBestseller() {
        return getAverageRating() >= 4.5;
    }
    public void restock(int quantity) {
        stock += quantity;
        System.out.println("Restocked \"" + getTitle() + "\" by " + quantity + ". New stock: " + stock);
    }
    public String getMediaType() {
        return isBestseller() ? "Bestselling Book" : "Book";
    }
    public String toString() {
        return super.toString() + " | Stock: " + stock + " | Avg Rating: " + String.format("%.1f", getAverageRating());
    }
}