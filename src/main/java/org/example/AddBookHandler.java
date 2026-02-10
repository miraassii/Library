package org.example;

public class AddBookHandler implements Command_Handler{
    private BookManager library;

    public AddBookHandler(BookManager library) {
        this.library = library;
    }

    @Override
    public void validate(String[] args) {
        if (args.length != 3) {
            System.out.println("Error: add command requires 3 arguments: <name> <author> <quantity>");
            throw new IllegalArgumentException("Invalid number of arguments");
        }
        try {
            int quantity = Integer.parseInt(args[2]);
            if (quantity <= 0) {
                System.out.println("Error: quantity must be a positive number");
                throw new IllegalArgumentException("Invalid quantity");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: quantity must be a valid number");
            throw new IllegalArgumentException("Invalid quantity format");
        }
    }

    @Override
    public void execute(String[] args) {
        library.addBook(args[0],args[1], Integer.parseInt(args[2]));
    }
}
