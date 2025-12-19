import java.util.Random;
import java.util.Scanner;

public class GridAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int p;
        System.out.print("Enter array size (for P×P array): ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input. Please enter a valid number.");
            return;
        }
        p = sc.nextInt();
        if (p <= 0) {
            System.out.println("Array size must be greater than zero.");
            return;
        }
        int[][] grid = new int[p][p];
        for (int i = 0; i < p; i++) {
            for (int j = 0; j < p; j++) {
                int evenNumber = (random.nextInt(8) + 1) * 2; // 2 to 16
                grid[i][j] = evenNumber;
            }
        }
        System.out.println("\nGenerated Grid:");
        displayGrid(grid, -1);
        System.out.print("\nEnter a number to highlight (even number 2–16): ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input. Please enter a valid even number.");
            return;
        }

        int highlight = sc.nextInt();

        if (highlight < 2 || highlight > 16 || highlight % 2 != 0) {
            System.out.println("Invalid input. Please enter an even number between 2 and 16.");
            return;
        }

        int count = 0;
        System.out.println("\nHighlighted Grid:");
        for (int i = 0; i < p; i++) {
            for (int j = 0; j < p; j++) {
                if (grid[i][j] == highlight) {
                    System.out.print("[" + grid[i][j] + "] ");
                    count++;
                } else {
                    System.out.print(grid[i][j] + "  ");
                }
            }
            System.out.println();
        }
        System.out.println("\nNumber of times " + highlight + " occurred: " + count);

        sc.close();
    }
    private static void displayGrid(int[][] grid, int highlight) {
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                System.out.print(grid[i][j] + "  ");
            }
            System.out.println();
        }
    }
}
