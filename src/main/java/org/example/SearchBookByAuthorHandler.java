package org.example;

import java.util.List;

public  class SearchBookByAuthorHandler implements Command_Handler{
    private BookManager library;
    public SearchBookByAuthorHandler(BookManager library) {
        this.library = library;
    }
    @Override
    public void validate(String[] args) {
        if (args.length != 1) {
            System.out.println("Invalid number of arguments");
            throw new IllegalArgumentException("Invalid number of arguments");
        }
    }

    @Override
    public void execute(String[] args) {
        List<Book> books= library.searchBooksByAuthor(args[0]);
        if (books.isEmpty()) {
            System.out.println("Book not found: " + args[0]);
        }
        else {
            for (Book book : books)
                System.out.println(book);
        }
    }
}
