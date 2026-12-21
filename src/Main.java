import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            Game game = new Game();
            game.run(input);
        }
    }
}
