import java.util.Random;
import java.util.Scanner;

public class Ass02_Craps {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        long seed = System.currentTimeMillis();
        if (args.length > 0) {
            try {
                seed = Long.parseLong(args[0]);
            } catch (NumberFormatException ignored) {}
        }

        Random rnd = new Random(seed);
        System.out.println("=== Craps Game ===");
        System.out.println("RNG seed: " + seed);
        System.out.println();

        boolean playAgain;
        do {
            int[] roll = rollDice(rnd);
            int d1 = roll[0], d2 = roll[1];
            int sum = d1 + d2;
            printRoll(d1, d2, sum);

            if (sum == 2 || sum == 3 || sum == 12) {
                System.out.println("Craps! You crapped out. You lose.");
            } else if (sum == 7 || sum == 11) {
                System.out.println("Natural! You win.");
            } else {
                int point = sum;
                System.out.println("The point is set to " + point + ".");
                boolean resolved = false;
                while (!resolved) {
                    int[] next = rollDice(rnd);
                    int nd1 = next[0], nd2 = next[1];
                    int nsum = nd1 + nd2;
                    printRoll(nd1, nd2, nsum);
                    if (nsum == point) {
                        System.out.println("Made point and won.");
                        resolved = true;
                    } else if (nsum == 7) {
                        System.out.println("Got a seven and lost.");
                        resolved = true;
                    } else {
                        System.out.println("Trying for point...");
                    }
                }
            }

            playAgain = askYesNo(in, "Play again? (Y/N): ");
            System.out.println();
        } while (playAgain);

        System.out.println("Thanks for playing!");
    }

    private static int[] rollDice(Random rnd) {
        int die1 = rnd.nextInt(6) + 1;
        int die2 = rnd.nextInt(6) + 1;
        return new int[]{die1, die2};
    }

    private static void printRoll(int d1, int d2, int sum) {
        System.out.printf("Roll: die1=%d, die2=%d → sum=%d%n", d1, d2, sum);
    }

    private static boolean askYesNo(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = in.nextLine().trim();
            if (line.equalsIgnoreCase("Y")) return true;
            if (line.equalsIgnoreCase("N")) return false;
            System.out.println("Please enter Y or N.");
        }
    }
}
