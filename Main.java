import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InputHelper inputHelper = new InputHelper();
        System.out.println("Maze Solver - Recursion and Backtracking\n");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = inputHelper.readInt("Enter your choice: ", 1, 3);
            switch (choice) {
                case 1:
                    Maze sampleMaze = createSampleMaze();
                    solveMaze(sampleMaze);
                    break;
                case 2:
                    Maze customMaze = inputHelper.createCustomMaze();
                    solveMaze(customMaze);
                    break;
                case 3:
                    running = false;
                    System.out.println("Exiting Maze Solver. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please choose 1, 2, or 3.");
            }
            System.out.println();
        }

        inputHelper.close();
    }

    private static void printMenu() {
        System.out.println("Menu:");
        System.out.println("1. Use sample maze");
        System.out.println("2. Enter custom maze");
        System.out.println("3. Exit");
    }

    private static Maze createSampleMaze() {
        int[][] sampleGrid = {
            {1, 0, 1, 1, 1},
            {1, 1, 1, 0, 1},
            {0, 1, 0, 1, 1},
            {1, 1, 1, 1, 0},
            {0, 0, 0, 1, 1}
        };
        return new Maze(sampleGrid);
    }

    private static void solveMaze(Maze maze) {
        System.out.println("Original Maze:");
        maze.printMaze();

        MazeSolver solver = new MazeSolver();
        long startTime = System.nanoTime();
        int totalPaths = solver.solve(maze);
        long endTime = System.nanoTime();
        double elapsedMillis = (endTime - startTime) / 1_000_000.0;

        if (totalPaths > 0) {
            System.out.println("\nSolved Maze (one valid path marked with '*'):");
            maze.printMaze(solver.getSolutionPath());
            System.out.println("\nTotal possible paths: " + totalPaths);
        } else {
            System.out.println("\nNo Path Found");
        }

        System.out.printf("Execution Time: %.3f ms%n", elapsedMillis);
    }
}
