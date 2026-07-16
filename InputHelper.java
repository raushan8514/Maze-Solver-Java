import java.util.Scanner;

public class InputHelper {
    private final Scanner scanner;

    public InputHelper() {
        scanner = new Scanner(System.in);
    }

    public int readInt(String prompt, int minValue, int maxValue) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value < minValue || value > maxValue) {
                    System.out.println("Please enter a number between " + minValue + " and " + maxValue + ".");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    public int readInt(String prompt, int minValue) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value < minValue) {
                    System.out.println("Please enter a number greater than or equal to " + minValue + ".");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    public Maze createCustomMaze() {
        System.out.println("\nCustom Maze Input");
        int rows = readInt("Enter number of rows: ", 1);
        int cols = readInt("Enter number of columns: ", 1);
        int[][] grid = new int[rows][cols];

        System.out.println("Enter maze values row by row. Use 1 for open path and 0 for blocked cell.");
        for (int i = 0; i < rows; i++) {
            boolean validRow = false;
            while (!validRow) {
                System.out.print("Row " + (i + 1) + " (" + cols + " values): ");
                String line = scanner.nextLine().trim();
                String[] tokens = line.split("\\s+");
                if (tokens.length != cols) {
                    System.out.println("Please enter exactly " + cols + " values.");
                    continue;
                }

                boolean rowValid = true;
                for (int j = 0; j < cols; j++) {
                    try {
                        int value = Integer.parseInt(tokens[j]);
                        if (value != 0 && value != 1) {
                            System.out.println("Only 0 and 1 are allowed. Please try again.");
                            rowValid = false;
                            break;
                        }
                        grid[i][j] = value;
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number format. Please enter only integers 0 or 1.");
                        rowValid = false;
                        break;
                    }
                }
                validRow = rowValid;
            }
        }

        return new Maze(grid);
    }

    public void close() {
        scanner.close();
    }
}
