import java.util.Random;
import java.util.Scanner;

public class Ass_01_Craps {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rnd = new Random();

        boolean playAgain = true;

        System.out.println("Welcome to the Craps Game Simulation! ");

        while (playAgain) {

            int die1 = rnd.nextInt(6) + 1;
            int die2 = rnd.nextInt(6) + 1;
            int sum = die1 + die2;

            System.out.println("\nRolling the dice...");
            System.out.println("Die 1: " + die1);
            System.out.println("Die 2: " + die2);
            System.out.println("Sum: " + sum);

            if (sum == 2 || sum == 3 || sum == 12) {
                System.out.println("Craps! You lose!");
            } else if (sum == 7 || sum == 11) {
                System.out.println("Natural! You win!");
            } else {
                int point = sum;
                System.out.println("Point is now: " + point);
                boolean rolling = true;


                while (rolling) {
                    System.out.println("\nTrying for point...");
                    die1 = rnd.nextInt(6) + 1;
                    die2 = rnd.nextInt(6) + 1;
                    sum = die1 + die2;

                    System.out.println("Die 1: " + die1);
                    System.out.println("Die 2: " + die2);
                    System.out.println("Sum: " + sum);

                    if (sum == point) {
                        System.out.println("Made the point! You win!");
                        rolling = false;
                    } else if (sum == 7) {
                        System.out.println("Got a seven! You lose!");
                        rolling = false;
                    }
                }
            }

            System.out.print("\nPlay again? (y/n): ");
            String response = input.nextLine().trim().toLowerCase();
            if (!response.equals("y")) {
                playAgain = false;
                System.out.println("Thanks for playing!");
            }
        };

        input.close();
    }
}
