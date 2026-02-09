package org.example;

public class Main {
    public static void main(String[] args) {
        CommandHandler commandHandler = new CommandHandler();
      while(true){
          commandHandler.handleCommands();
      }
    }
}