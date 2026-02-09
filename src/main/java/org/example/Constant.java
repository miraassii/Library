package org.example;

public class Constant
{
    public static final String MENU = """
            ========================================
                    BOOK MANAGEMENT SYSTEM
            ========================================
            Available Commands:
            
            1. add book {name} {author} {qty}
               - Add a new book to the system
            
            2. remove book {name}
               - Remove a book from the system
            
            3. buy book {name}
               - Purchase a book (decreases quantity by 1)
            
            4. search {book_name}
               - Search for a book by name
            
            5. search {author_name}
               - Search for all books by an author
            
            6. search {create_date}
               - Search for books created on a specific date
               - Format: YYYY/MM/DD
            
            7. getRemainingBooks
               - Display all books with quantity > 0
            
            8. exit
               - Close the application
            
            ========================================
            """;
}
