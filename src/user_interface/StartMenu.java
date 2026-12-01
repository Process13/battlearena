package user_interface;

import game_classes.GameClassType;
import game_classes.SpecialTypeName;

public class StartMenu {

    public void showWelcomeMessage() {
        printLine();
        System.out.println("            BATTLE ARENA            ");
        printLine();
    }

    public void showMainMenu() {
        System.out.println("1. Play");
        System.out.println("2. Show classes");
        System.out.println("3. History");
        System.out.println("4. Quit");
    }

    public void showGoodbyeMessage() {
        System.out.println("Goodbye!");

    }

    public void showClasses() {
        printLine();
        System.out.println("1. [" + GameClassType.WARRIOR.getClassName() + "] Special ability: " + SpecialTypeName.DEFEND.getName());
        System.out.println("2. [" + GameClassType.MAGE.getClassName() + "] Special ability: " + SpecialTypeName.HEAL.getName());
        System.out.println("3. [" + GameClassType.ROGUE.getClassName() + "] Special ability: " + SpecialTypeName.BACKSTAB.getName());
        printLine();
    }

    public void printLine() {
        System.out.println("-------------------------------------");
    }
}
