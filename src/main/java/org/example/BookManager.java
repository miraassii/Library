package org.example;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class BookManager {
    Map<String, Book> booksByName = new HashMap<String, Book>();
    void addBook(String author, String name, int quantity) {
        LocalDate date = LocalDate.now();
        Book b =new Book(name,author,quantity,date);
        booksByName.put(name,b);
    }

    boolean removeBook(String name) {
        Book b = booksByName.get(name);
        if (b == null)
            return false;
     booksByName.remove(name);
      return true;
    }

    boolean buyBook(String name) {
        Book b = booksByName.get(name);
        if (b == null) {
            return false;
        }
        if (b.getQuantity() <= 0) {
            return false;
        }
        b.decreaseQuantity();
        return true;
    }

    Book searchBookByName(String name) {
        return booksByName.get(name);
    }
    List<Book> searchBooksByAuthor(String author) {
       return booksByName.values().stream().filter(b ->b.getAuthor().equals(author)).collect(Collectors.toList());
    }
    List<Book> searchBooksByDate(LocalDate date) {
        return booksByName.values().stream().filter(b -> b.getDate().equals(date)).collect(Collectors.toList());

    }
    List<Book> getRemBooks() {
        return booksByName.values().stream().filter(b-> b.getQuantity()>0).collect(Collectors.toList());
    }



}
