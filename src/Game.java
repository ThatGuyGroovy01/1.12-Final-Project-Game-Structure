import java.util.Scanner;

public class Game {
    private Player player;

    public void run(Scanner input) {
        boolean running = true;
        while (running) {
            showMenu();
            if (!input.hasNextLine()) {
                break;
            }
            String choice = input.nextLine().trim();
            switch (choice) {
                case "1":
                    startGame(input);
                    break;
                case "2":
                    showStatus();
                    break;
                case "3":
                    System.out.println("Start a game, then check your status. Exploration is coming next.");
                    break;
                case "4":
                    running = false;
                    break;
                default:
                    System.out.println("Please enter a number from 1 to 4.");
            }
        }
        System.out.println("Goodbye, traveler!");
    }

    private void showMenu() {
        System.out.println("\n=== Lantern Keep ===");
        System.out.println("1. New game");
        System.out.println("2. Player status");
        System.out.println("3. How to play");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");
    }

    private void startGame(Scanner input) {
        System.out.print("Enter your name: ");
        if (!input.hasNextLine()) {
            return;
        }
        String name = input.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("A name is required. Returning to the menu.");
            return;
        }
        player = new Player(name);
        Room entrance = new Room("Gatehouse", "A single lantern burns beside the locked gate.");
        System.out.println("Welcome, " + player.getName() + "!");
        entrance.describe();
    }

    private void showStatus() {
        if (player == null) {
            System.out.println("Start a new game first.");
        } else {
            System.out.println(player.getName() + " | Health: " + player.getHealth());
        }
    }
}
