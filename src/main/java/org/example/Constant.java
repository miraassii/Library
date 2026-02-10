package org.example;

public class Constant
{
    public static final String MENU = """
            ========================================
                    BOOK MANAGEMENT SYSTEM
            ========================================
            Available Commands:
            
            • add <name> <author> <quantity>
              Add a new book to the system
              Example: add "Harry Potter" "J.K. Rowling" 5
            
            • remove <name>
              Remove a book from the system
              Example: remove "Harry Potter"
            
            • buy <name>
              Purchase a book (decreases quantity by 1)
              Example: buy "Harry Potter"
            
            • searchByName <book_name>
              Search for a book by name
              Example: searchByName "Harry Potter"
            
            • searchByAuthor <author_name>
              Search for all books by an author
              Example: searchByAuthor "J.K. Rowling"
            
            • searchByDate <create_date>
              Search for books created on a specific date (Format: YYYY/MM/DD)
              Example: searchByDate 2024/01/15
            
            • Remaining
              Display all books with quantity > 0
            
            • exit
              Close the application
            
            ========================================
            Enter your command:
            """;
}