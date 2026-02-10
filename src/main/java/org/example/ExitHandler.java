package org.example;

public class ExitHandler implements Command_Handler{
    @Override
    public void validate(String[] args) {

    }

    @Override
    public void execute(String[] args) {
        System.out.println("Exiting Book Management System...");
        System.exit(0);
    }
}
