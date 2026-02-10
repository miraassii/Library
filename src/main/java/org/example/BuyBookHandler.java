package org.example;

public  class BuyBookHandler implements Command_Handler{
    private BookManager library;
    public BuyBookHandler(BookManager library) {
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
        if (library.buyBook(args[0])) {
            System.out.println("Book bought successfully");
        } else {
            System.out.println("Error: Book not found or out of stock");
        }
    }
}
