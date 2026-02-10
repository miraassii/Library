package org.example;

public class RemoveBookHandler implements Command_Handler{
    private BookManager library;

    public RemoveBookHandler(BookManager library) {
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
        if( library.removeBook(args[0]))
            System.out.println("Book removed successfully");
        else
            System.out.println("Book not found");
    }
}
