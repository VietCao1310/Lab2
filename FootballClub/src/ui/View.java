package ui;

import java.util.List;
import java.util.Scanner;

public class View {

    private final Scanner sc;
    //object input
    public View(Scanner sc) {
        this.sc = sc;
    }

    public int showMainMenu() {

        System.out.println("===== Football Club =====");
        
        String[] options = {"List of all clubs",
            "Add a new club",
            "Search for a club by ID",
            "Update a club by ID",
            "List of all clubs with budget ≤ input value",
            "List all players",
            "Search players by partial player name",
            "Add a new player",
            "Remove a player with ID",
            "Update a player with ID",
            "List all players by a specific position",
            "Save data to files",
            "Load data from files",
            "Quit program"};

        Menu.showMenu(options);
        return Integer.parseInt(sc.nextLine());
    }
    
    public String readString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }
    
        //when update 
    public String readStringAllowEmpty(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }
    
    public double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = sc.nextLine().trim();
                double value = Double.parseDouble(input);
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number, try again!");
            }
        }
    }
    
    public void showMessage(String msg) {
        System.out.println(msg);
    }
}