package org.example;

public class Application {
    HandlerManagement manager= new HandlerManagement();
    BookManager library = new BookManager();
    Command_Handler ad = new AddBookHandler(library) ;
    Command_Handler ab = new BuyBookHandler(library);
    Command_Handler rb = new RemoveBookHandler(library);
    Command_Handler sn = new SearchBookByNameHandler(library) ;
    Command_Handler sa = new SearchBookByAuthorHandler(library);
    Command_Handler sd = new SearchBookByDateHandler(library);
    Command_Handler gr= new GetRemBooksHandler(library);
    Command_Handler ex = new ExitHandler();

    void addHandlers ()
    {
        manager.registerCommand("add", ad);
        manager.registerCommand("buy", ab);
        manager.registerCommand("remove", rb);
        manager.registerCommand("searchByName", sn);
        manager.registerCommand("searchByAuthor", sa);
        manager.registerCommand("searchByDate", sd);
        manager.registerCommand("Remaining", gr);
        manager.registerCommand("exit", ex);
    }
    void runApplication()
    {
        addHandlers();
        System.out.println(Constant.MENU);
        manager.processCommand();
    }


}
