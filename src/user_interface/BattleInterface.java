package user_interface;

import game_classes.GameClassType;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class BattleInterface {
    private final Scanner scanner;

    public BattleInterface(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readPlayerName() {
        while (true) {
            System.out.println("Enter your name: ");
            String name = scanner.nextLine();
            if (name.equalsIgnoreCase("empty")){
                System.out.println("You clever bastard");
                return name;
            }
            if (!name.isEmpty()) {
                return name;
            }
            System.out.println("Name can not be empty");
        }
    }

    public GameClassType readCharacterChoice() {
        GameClassType[] gameClassTypes = GameClassType.values();
        for (int i = 0; i < gameClassTypes.length; i++) {
            System.out.println((i + 1) + ". " + gameClassTypes[i].getClassName());
        }
        int choice = readInt(1, gameClassTypes.length);
        return gameClassTypes[choice - 1];
    }

    public int readInt(int min, int max) {
        while (true) {
            System.out.println("Choose number between " + min + " and " + max + ": ");
            String input = scanner.nextLine().trim();

            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Incorrect input, try again");
            } catch (NumberFormatException e) {

                System.out.println("Thats not a valid number! Try again!");
            }
        }
    }

    public void waitForEnterKey() throws NoSuchElementException {
        try {
            System.out.println("Press Enter key to continue...");
            scanner.nextLine();
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e);
        }
    }
}
