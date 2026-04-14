package org.example;

import java.util.ArrayList;
import java.util.List;

public class Store {
    private List<Media> media;
    private List<User> users;



    public Store() {
        this.media = new ArrayList<>();
        this.users = new ArrayList<>();
    }

    public List<Media> getMedia() {
        return media;
    }

    public void setMedia(List<Media> media) {
        this.media = media;
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public void addUser(User user) {
        users.add(user);
        System.out.println("User \"" + user.getUserName() + "\" registered.");
    }

    public User[] displayUsers() {
        System.out.println("\n=== Registered Users ===");
        for (User u : users) System.out.println("  " + u);
        return users.toArray(new User[0]);
    }

    public void addMedia(Media m) {
        media.add(m);
        System.out.println("Media added: " + m.getTitle());
    }

    public Media[] displayMedias() {
        System.out.println("\n=== Available Media ===");
        for (Media m : media) System.out.println("  " + m);
        return media.toArray(new Media[0]);
    }

    public Book searchBook(String title) {
        for (Media m : media) {
            if (m instanceof Book && m.getTitle().equalsIgnoreCase(title)) {
                return (Book) m;
            }
        }
        System.out.println("Book \"" + title + "\" not found.");
        return null;
    }
}
