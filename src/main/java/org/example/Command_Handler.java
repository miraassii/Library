package org.example;

public interface Command_Handler {
    void execute(String [] args);
    void validate (String [] args);
}
