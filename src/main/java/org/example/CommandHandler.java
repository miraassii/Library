package org.example;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class CommandHandler {
    private String choice;
    private BookManager library=new BookManager();
    Scanner in = new Scanner(System.in);

    void handleCommands()
    {

        System.out.println(Constant.MENU);
        System.out.println("Please enter a valid choice");
        this.choice = in.nextLine();
        switch (choice)
        {
            case "1":
                addBook();
                break;
            case "2":
                removeBook();
                break;
            case "3":
                buyBook();
                break;
            case "4":
                searchBookByName();
                break;

            case "5":
                searchBookByAuthor();
                break;
            case "6":
                searchBookByDate();
                break;
            case "7":
                 getRemBooks();
                 break;
            case "8":
                 exitfun();
                 break;

            default:
                System.out.println("Invalid choice");
                handleCommands();
                break;
        }
    }
    void addBook(){
        System.out.println("Adding a new book");
        try {
            System.out.println("Enter the name of the book: ");
            String bookName = in.nextLine().trim();
            if (bookName.isEmpty()) {
                System.out.println("Error: Book name cannot be empty");
                return;
            }
            System.out.println("Enter the author: ");
            String author = in.nextLine().trim();
            if (author.isEmpty()) {
                System.out.println("Error: Author name cannot be empty");
                return;
            }
            int quantity = 0;
            boolean validInput = false;
            while (!validInput) {
                try {
                    System.out.println("Enter the quantity: ");
                    quantity = in.nextInt();
                    if (quantity <= 0) {
                        System.out.println("Error: Quantity must be greater than 0. Please try again.");
                    } else {
                        validInput = true;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Error: Invalid input. Quantity must be a number. Please try again.");
                    in.nextLine(); // Clear the invalid input
                }
            }
            library.addBook(author, bookName, quantity);
            System.out.println("Book added successfully");

        } catch (Exception e) {
            System.out.println("Error: An unexpected error occurred - " + e.getMessage());
        }
    }

    void removeBook(){
        System.out.println("Removing a book");
        for (Book book : library.booksByName.values())
            System.out.println(book);
        try {
            System.out.println("Enter the name of the book: ");
            String bookName = in.nextLine().trim();
            if (bookName.isEmpty()) {
                System.out.println("Error: Book name cannot be empty");
                return;
            }
           if( library.removeBook(bookName))
             System.out.println("Book removed successfully");
           else
               System.out.println("Book not found");

        }
        catch (Exception e) {
            System.out.println("Error: An unexpected error occurred - " + e.getMessage());
        }
    }

    void buyBook(){
        System.out.println("Buying a book");
        for (Book book : library.booksByName.values())
            System.out.println(book);
        try{
        System.out.println("Enter the name of the book: ");
        String bookName = in.nextLine().trim();
        if (bookName.isEmpty()) {
        System.out.println("Error: Book name cannot be empty");
        return;}
            if (library.buyBook(bookName)) {
                System.out.println("Book bought successfully");
            } else {
                System.out.println("Error: Book not found or out of stock");
            }
        }
        catch (Exception e) {
            System.out.println("Error: An unexpected error occurred - " + e.getMessage());
        }
    }

    void searchBookByName(){
        System.out.println("Searching a book by name");
        try {
            System.out.println("Enter the name of the book: ");
            String bookName = in.nextLine().trim();
            if (bookName.isEmpty()) {
                System.out.println("Error: Book name cannot be empty");
                return;
            }
            Book book = library.searchBookByName(bookName);

            if (book != null) {
                System.out.println(book);
            } else {
                System.out.println("Book not found: " + bookName);
            }
        }
        catch (Exception e) {
            System.out.println("Error: An unexpected error occurred - " + e.getMessage());
        }
    }
    void searchBookByAuthor(){
        System.out.println("Searching a book by author");
       try {
           System.out.println("Enter the name of the author: ");
           String author = in.nextLine().trim();
           if (author.isEmpty()) {
               System.out.println("Error: Author name cannot be empty");
               return;
           }
           List<Book> books= library.searchBooksByAuthor(author);
           if (books.isEmpty()) {
               System.out.println("Book not found: " + author);
           }
           else {
               for (Book book : books)
                   System.out.println(book);
           }
       }
       catch (Exception e) {
           System.out.println("Error: An unexpected error occurred - " + e.getMessage());
       }

    }
    void searchBookByDate(){
        System.out.println("Searching a book by date");
        try {
            System.out.println("Enter the date of the book: ");
           String date = in.nextLine().trim();

            if (date.isEmpty()) {
                System.out.println("Error: Date cannot be empty");
                return;
            }
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/M/d");
            LocalDate date1 = LocalDate.parse(date, formatter);
            List<Book> books= library.searchBooksByDate(date1);
            if (books.isEmpty()) {
                System.out.println("Book not found: " + date);
            }
            else {
              for (Book book : books)
                  System.out.println(book);
            }
        }
        catch (Exception e) {
            System.out.println("Error: An unexpected error occurred - " + e.getMessage());
        }
    }
    void getRemBooks()
    {
        System.out.println("Getting rem books");
        List<Book> books = library.getRemBooks();
        if (books.isEmpty()) {
            System.out.println("List is empty");
        }
        else {
            for (Book book : books)
              System.out.println(book);
        }
    }
    void exitfun()
    {
        System.out.println("Exiting Book Management System...");
        System.exit(0);

    }
}
