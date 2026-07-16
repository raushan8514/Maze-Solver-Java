public class MazeSolver {
    private int totalSolutions;
    private int[][] firstSolutionPath;

    public int solve(Maze maze) {
        totalSolutions = 0;
        firstSolutionPath = null;

        if (maze == null) {
            throw new IllegalArgumentException("Maze cannot be null.");
        }

        int rows = maze.getRows();
        int cols = maze.getCols();
        int[][] grid = maze.getGrid();

        if (grid[0][0] == 0 || grid[rows - 1][cols - 1] == 0) {
            return 0;
        }

        boolean[][] visited = new boolean[rows][cols];
        int[][] currentPath = new int[rows][cols];

        backtrack(0, 0, maze, visited, currentPath);
        return totalSolutions;
    }

    public int[][] getSolutionPath() {
        return firstSolutionPath;
    }

    private void backtrack(int row, int col, Maze maze, boolean[][] visited, int[][] currentPath) {
        int rows = maze.getRows();
        int cols = maze.getCols();
        int[][] grid = maze.getGrid();

        if (!isValid(row, col, maze, visited)) {
            return;
        }

        visited[row][col] = true;
        currentPath[row][col] = 1;

        if (row == rows - 1 && col == cols - 1) {
            totalSolutions++;
            if (firstSolutionPath == null) {
                firstSolutionPath = copyPath(currentPath);
            }
        } else {
            backtrack(row - 1, col, maze, visited, currentPath); // Up
            backtrack(row + 1, col, maze, visited, currentPath); // Down
            backtrack(row, col - 1, maze, visited, currentPath); // Left
            backtrack(row, col + 1, maze, visited, currentPath); // Right
        }

        visited[row][col] = false;
        currentPath[row][col] = 0;
    }

    private boolean isValid(int row, int col, Maze maze, boolean[][] visited) {
        int rows = maze.getRows();
        int cols = maze.getCols();
        int[][] grid = maze.getGrid();

        if (row < 0 || row >= rows || col < 0 || col >= cols) {
            return false;
        }
        if (visited[row][col]) {
            return false;
        }
        return grid[row][col] == 1;
    }

    private int[][] copyPath(int[][] currentPath) {
        int rows = currentPath.length;
        int cols = currentPath[0].length;
        int[][] copy = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            System.arraycopy(currentPath[i], 0, copy[i], 0, cols);
        }
        return copy;
    }
}
