package org.example;

public class SearchBookByNameHandler implements Command_Handler{
    private BookManager library;
    public SearchBookByNameHandler(BookManager library) {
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
        Book book = library.searchBookByName(args[0]);
        if ( book != null) {
            System.out.println(book);
        } else {
            System.out.println("Book not found: " + args[0]);
        }
    }
}
