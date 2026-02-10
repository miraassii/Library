package org.example;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.logging.Handler;

public class HandlerManagement {
    Map<String, Command_Handler> commands = new HashMap<>();
    Scanner scanner =new Scanner(System.in);

    void registerCommand(String name, Command_Handler handler) {
        commands.put(name, handler);
    }
    Command_Handler getCommand(String name) {
        return commands.get(name);
    }
    void processCommand()
    {
        String input = scanner.nextLine().trim();

        String command = input.split(" ")[0];
        String[] args = input.contains(" ") ? input.substring(input.indexOf(" ") + 1).split(" ") : new String[0];

        Command_Handler handler = getCommand(command);
        if (handler != null) {
            try {
                handler.validate(args);
                handler.execute(args);
            } catch (IllegalArgumentException e) {
                // Validation failed, error already printed
            }
        }
            else {
            System.out.println("Unknown command: " + command);
        }
    }
}
