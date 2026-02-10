package org.example;

import java.time.LocalDate;

public class Book {
    private String name;
    private String author;
    private int quantity;
    private LocalDate date;

    String  getName() {
        return name;
    }
    String getAuthor() {
        return author;
    }
    int getQuantity() {
        return quantity;
    }
    LocalDate getDate() {
        return date;
    }
    Book(String name, String author, int quantity, LocalDate date) {
        this.name = name;
        this.author = author;
        this.quantity = quantity;
        this.date = date;

    }
    void decreaseQuantity() {
        quantity--;
    }
    @Override
    public String toString() {
        return "Book{" +
                "name='" + name + '\'' +
                ", author='" + author + '\'' +
                ", quantity=" + quantity +
                ", date=" + date +
                '}';
    }
}
