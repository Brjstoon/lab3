package org.example;
import java.util.ArrayList;
import java.util.List;


public class User {
    private String username;
    private String email;
    private List<Media> purchaseMediaList;
    private List<Media> shoppingCart;


    public User(String username, String email) {
        this.username = username;
        this.email = email;
        this.purchaseMediaList = new ArrayList<>();
        this.shoppingCart = new ArrayList<>();
    }

    public User(String username, String email, List<Media> purchaseMediaList, List<Media> shoppingCart) {
        this.username = username;
        this.email = email;
        this.purchaseMediaList = purchaseMediaList;
        this.shoppingCart = shoppingCart;
    }

    public String getUserName() {
        return username;
    }

    public void setUserName(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Media> getPurchaseMediaList() {
        return purchaseMediaList;
    }

    public void setPurchaseMediaList(List<Media> purchaseMediaList) {
        this.purchaseMediaList = purchaseMediaList;
    }

    public List<Media> getShoppingCart() {
        return shoppingCart;
    }

    public void setShoppingCart(List<Media> shoppingCart) {
        this.shoppingCart = shoppingCart;
    }

    public void addToCart(Media media) {
        shoppingCart.add(media);
        System.out.println("\"" + media.getTitle() + "\" added to " + username + "'s cart.");
    }

    public void removeFromCart(Media media) {
        if (shoppingCart.remove(media)) {
            System.out.println("\"" + media.getTitle() + "\" removed from " + username + "'s cart.");
        } else {
            System.out.println("Item not found in cart.");
        }
    }
    public void checkOut() {
        if (shoppingCart.isEmpty()) {
            System.out.println(username + "'s cart is empty.");
            return;
        }
        System.out.println("\n--- Checkout for " + username + " ---");
        for (Media media : new ArrayList<>(shoppingCart)) {
            if (media instanceof Book) {
                ((Book) media).purchase(this);
            } else if (media instanceof Movie) {
                ((Movie) media).watch(this);
            } else if (media instanceof Music) {
                ((Music) media).listen(this);
            } else {
                purchaseMediaList.add(media);
                System.out.println("Purchased: " + media.getTitle());
            }
        }
        shoppingCart.clear();
        System.out.println("Checkout complete!\n");
    }
    public String toString() {
        return "Username: " + username + ", Email: " + email;
    }

}
