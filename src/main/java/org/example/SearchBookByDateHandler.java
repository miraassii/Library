package org.example;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class SearchBookByDateHandler implements Command_Handler{
    private BookManager library;
    public SearchBookByDateHandler(BookManager library) {
        this.library = library;
    }
    @Override
    public void validate(String[] args) {
        if (args.length != 1) {
            System.out.println("Invalid number of arguments");
            throw new IllegalArgumentException("Invalid number of arguments");
        }
        if (!args[0].matches("\\d{4}/\\d{2}/\\d{2}")) {
            System.out.println("Error: date must be in format YYYY/MM/DD");
            throw new IllegalArgumentException("Invalid date format");
        }
    }

    @Override
    public void execute(String[] args) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/M/d");
        LocalDate date1 = LocalDate.parse(args[0], formatter);
        List<Book> books= library.searchBooksByDate(date1);
        if (books.isEmpty()) {
            System.out.println("Book not found: " + args[0]);
        }
        else {
            for (Book book : books)
                System.out.println(book);
        }
}
}
