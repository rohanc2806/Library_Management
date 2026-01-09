package com.library;

public class Book {

    private String isbn;
    private String title;
    private String author;
    private String category;
    private int totalCopies;
    private int availableCopies;
    private double price;

    //Constructor
    public Book(String isbn, String title, String author, String category, int totalCopies, int availableCopies, double price){
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.category = category;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
        this.price = price;
    }

    //Getters
    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public double getPrice() {
        return price;
    }

    // Setters
    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    //logic
    public void decreaseAvailable(){
        if(availableCopies > 0)
                availableCopies--;
    }

    public void increaseAvailable(){
        if(availableCopies < totalCopies)
                availableCopies++;
    }

    public boolean isAvailable(){
        return availableCopies > 0;
    }

    public void addCopies(int count){
        totalCopies += count;
        availableCopies += count;
    }

    public void displayInfo(){
        System.out.println("\n" + "=".repeat(70));
        System.out.printf("ISBN: %s\n", isbn);
        System.out.printf("Title: %s\n", title);
        System.out.printf("Author: %s\n", author);
        System.out.printf("Category: %s\n", category);
        System.out.printf("Total Copies: %d | Available: %d\n", totalCopies, availableCopies);
        System.out.printf("Price: ₹%.2f\n", price);
        System.out.println("=".repeat(70));
    }

    @Override
    public String toString() {
        return String.format("Book{isbn='%s', title='%s', author='%s', category='%s', total=%d, available=%d, price=%.2f}",
                isbn, title, author, category, totalCopies, availableCopies, price);
    }

}