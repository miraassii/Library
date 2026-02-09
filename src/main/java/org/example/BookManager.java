package org.example;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BookManager {
    Map<String, Book> booksByName = new HashMap<String, Book>();
    Map<String, List<Book>> booksByAuthor = new HashMap<String, List<Book>>();
    Map<LocalDate, List<Book>> booksByDate = new HashMap<LocalDate ,List<Book>>();
    Map<String, Book> RemBooks = new HashMap<String, Book>();
    void addBook(String author, String name, int quantity) {

        LocalDate date = LocalDate.now();
        Book b =new Book(name,author,quantity,date);
        booksByAuthor.putIfAbsent(author, new ArrayList<>());
        booksByAuthor.get(author).add(b);
        booksByDate.putIfAbsent(date, new ArrayList<>());
        booksByDate.get(date).add(b);
        booksByName.put(name,b);
        RemBooks.put(name,b);
        System.out.println(booksByName.get(name).toString());
        System.out.println("Adding " + name + " to " + author);
    }
    boolean removeBook(String name) {
        Book b = booksByName.get(name);
        if (b == null)
            return false;
     booksByName.remove(name);
     booksByAuthor.get(b.getAuthor()).remove(b);
     booksByDate.get(b.getDate()).remove(b);
     RemBooks.remove(name);
      return true;
        }
    boolean buyBook(String name) {
        Book b = booksByName.get(name);
        if (b == null) {
            return false; // Book not found
        }

        if (b.getQuantity() <= 0) {
            return false; // Out of stock
        }

        b.decreaseQuantity();

        if (b.getQuantity() == 0) {
            RemBooks.remove(name);
        }

        return true; // Success
    }
    Book searchBookByName(String name) {
        return booksByName.get(name);
    }
    List<Book> searchBooksByAuthor(String author) {
        return booksByAuthor.get(author);
    }
    List<Book> searchBooksByDate(LocalDate date) {
        return booksByDate.get(date);
    }
    List<Book> getRemBooks() {
        return new ArrayList<>(RemBooks.values());
    }



}
