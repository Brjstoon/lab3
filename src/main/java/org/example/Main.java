package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        // ════════════════════════════════════════════
        //  1. Create Store
        // ════════════════════════════════════════════
        System.out.println("========== 1. Create Store ==========");
        Store store = new Store();

        // ════════════════════════════════════════════
        //  2. Create & Register Users
        // ════════════════════════════════════════════
        System.out.println("\n========== 2. Register Users ==========");
        User yasir = new User("Yasir", "yasir@email.com");
        User sara  = new User("Sara",  "sara@email.com");
        store.addUser(yasir);
        store.addUser(sara);
        store.displayUsers();

        // ════════════════════════════════════════════
        //  3. Create Media Items
        // ════════════════════════════════════════════
        System.out.println("\n========== 3. Create Media Items ==========");
        Novel        novel    = new Novel("The Great Gatsby", "F. Scott Fitzgerald", "ISBN-001", 15.99, 5, "Classic");
        AcademicBook academic = new AcademicBook("Clean Code", "Robert C. Martin",   "ISBN-002", 45.00, 3, "Software Engineering");
        Book         book     = new Book("1984",            "George Orwell",         "ISBN-003", 12.99, 10);
        Movie        movie1   = new Movie("Inception",       "Christopher Nolan",    "ISBN-004",  9.99, 148);
        Movie        movie2   = new Movie("Interstellar",    "Christopher Nolan",    "ISBN-005", 12.99, 169);
        Movie        movie3   = new Movie("The Dark Knight", "Christopher Nolan",    "ISBN-006", 11.99,  95);
        Music        music1   = new Music("Thriller",        "Michael Jackson",     "ISBN-007", 12.99, "Michael Jackson");
        Music        music2   = new Music("Bad",             "Michael Jackson",     "ISBN-008",  8.99, "Michael Jackson");
        System.out.println("Media objects created successfully.");

        // ════════════════════════════════════════════
        //  4. Add Media to Store
        // ════════════════════════════════════════════
        System.out.println("\n========== 4. Add Media to Store ==========");
        store.addMedia(novel);
        store.addMedia(academic);
        store.addMedia(book);
        store.addMedia(movie1);
        store.addMedia(movie2);
        store.addMedia(movie3);
        store.addMedia(music1);
        store.addMedia(music2);
        store.displayMedias();

        // ════════════════════════════════════════════
        //  5. Add Reviews & Check Average Rating
        // ════════════════════════════════════════════
        System.out.println("\n========== 5. Reviews & Average Ratings ==========");
        novel.addReview(new Review("Yasir", 5, "A timeless masterpiece!"));
        novel.addReview(new Review("Sara",  4, "Beautiful writing."));
        novel.addReview(new Review("Ali",   5, "Must read!"));

        academic.addReview(new Review("Yasir", 5, "Changed how I write code."));
        academic.addReview(new Review("Sara",  5, "Essential for every developer."));

        book.addReview(new Review("Yasir", 3, "Good, but dark."));
        book.addReview(new Review("Sara",  4, "Thought-provoking."));

        System.out.println("The Great Gatsby  avg rating: " + String.format("%.2f", novel.getAverageRating()));
        System.out.println("Clean Code        avg rating: " + String.format("%.2f", academic.getAverageRating()));
        System.out.println("1984              avg rating: " + String.format("%.2f", book.getAverageRating()));

        // ════════════════════════════════════════════
        //  6. isBestseller() & getMediaType() Labels
        // ════════════════════════════════════════════
        System.out.println("\n========== 6. Bestseller Check & Media Types ==========");
        System.out.println("The Great Gatsby  -> isBestseller: " + novel.isBestseller()    + " | type: " + novel.getMediaType());
        System.out.println("Clean Code        -> isBestseller: " + academic.isBestseller() + " | type: " + academic.getMediaType());
        System.out.println("1984              -> isBestseller: " + book.isBestseller()     + " | type: " + book.getMediaType());
        System.out.println("Inception         -> duration: 148 min | type: " + movie1.getMediaType());
        System.out.println("The Dark Knight   -> duration:  95 min | type: " + movie3.getMediaType());
        System.out.println("Thriller          -> price: $12.99     | type: " + music1.getMediaType());
        System.out.println("Bad               -> price:  $8.99     | type: " + music2.getMediaType());

        // ════════════════════════════════════════════
        //  7. Cart: Add, Remove, Checkout
        // ════════════════════════════════════════════
        System.out.println("\n========== 7. Shopping Cart & Checkout ==========");

        System.out.println("-- Yasir --");
        yasir.addToCart(novel);
        yasir.addToCart(movie1);
        yasir.addToCart(music1);
        yasir.removeFromCart(movie1);
        System.out.println("Yasir's cart size before checkout: " + yasir.getShoppingCart().size());
        yasir.checkOut();
        System.out.println("Yasir purchased items: " + yasir.getPurchaseMediaList().size());
        System.out.println("Novel stock after Yasir's purchase: " + novel.getStock());

        System.out.println("\n-- Sara --");
        sara.addToCart(academic);
        sara.addToCart(movie2);
        sara.addToCart(music2);
        sara.checkOut();
        System.out.println("Sara purchased items: " + sara.getPurchaseMediaList().size());

        System.out.println("\n-- Empty cart test --");
        yasir.checkOut();

        // ════════════════════════════════════════════
        //  8. Restock
        // ════════════════════════════════════════════
        System.out.println("\n========== 8. Restock ==========");
        System.out.println("Novel stock before restock: " + novel.getStock());
        novel.restock(10);
        System.out.println("Novel stock after restock:  " + novel.getStock());

        // ════════════════════════════════════════════
        //  9. Search Book
        // ════════════════════════════════════════════
        System.out.println("\n========== 9. Search Book ==========");
        Book found = store.searchBook("Clean Code");
        if (found != null)
            System.out.println("Found: " + found.getTitle() + " | Author: " + found.getAuteur());
        store.searchBook("Harry Potter");

        // ════════════════════════════════════════════
        // 10. Recommend Similar Movies
        // ════════════════════════════════════════════
        System.out.println("\n========== 10. Recommend Similar Movies ==========");
        List<Movie> movieCatalog = List.of(movie1, movie2, movie3);
        List<Movie> recs = movie1.recommendSimilarMovies(movieCatalog);
        System.out.println("Movies similar to \"" + movie1.getTitle() + "\" (same director):");
        if (recs.isEmpty()) System.out.println("  No recommendations found.");
        else recs.forEach(m -> System.out.println("  -> " + m.getTitle()));

        // ════════════════════════════════════════════
        // 11. Generate Music Playlist
        // ════════════════════════════════════════════
        System.out.println("\n========== 11. Generate Music Playlist ==========");
        List<Music> musicCatalog = List.of(music1, music2);
        List<Music> playlist = music1.generatePlaylist(musicCatalog);
        System.out.println("Playlist similar to \"" + music1.getTitle() + "\" (same artist):");
        if (playlist.isEmpty()) System.out.println("  No similar songs found.");
        else playlist.forEach(m -> System.out.println("  -> " + m.getTitle()));

        // ════════════════════════════════════════════
        // 12. Out-of-Stock Test
        // ════════════════════════════════════════════
        System.out.println("\n========== 12. Out-of-Stock Test ==========");
        AcademicBook thinBook = new AcademicBook("Data Structures", "Author X", "ISBN-009", 30.00, 1, "CS");
        store.addMedia(thinBook);

        User omar  = new User("Omar",  "omar@email.com");
        User layla = new User("Layla", "layla@email.com");
        store.addUser(omar);
        store.addUser(layla);

        omar.addToCart(thinBook);
        omar.checkOut();                // stock goes to 0

        layla.addToCart(thinBook);
        layla.checkOut();               // should say out of stock
    }
}