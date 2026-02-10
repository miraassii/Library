package org.example;

import java.util.List;

public class GetRemBooksHandler implements Command_Handler{
    private BookManager library;
    public GetRemBooksHandler (BookManager library) {
        this.library = library;
    }
    @Override
    public void validate(String[] args) {


    }

    @Override
    public void execute(String[] args) {
        List<Book> books = library.getRemBooks();
        if (books.isEmpty()) {
            System.out.println("List is empty");
        }
        else {
            for (Book book : books)
                System.out.println(book);
        }

    }
}
