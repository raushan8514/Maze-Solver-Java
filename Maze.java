public class Maze {
    private final int rows;
    private final int cols;
    private final int[][] grid;

    public Maze(int[][] grid) {
        this.rows = grid.length;
        this.cols = grid[0].length;
        this.grid = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            if (grid[i].length != cols) {
                throw new IllegalArgumentException("Inconsistent row length in maze grid.");
            }
            System.arraycopy(grid[i], 0, this.grid[i], 0, cols);
        }
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public int[][] getGrid() {
        int[][] copy = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            System.arraycopy(grid[i], 0, copy[i], 0, cols);
        }
        return copy;
    }

    public void printMaze() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }

    public void printMaze(int[][] solutionPath) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (solutionPath != null && solutionPath[i][j] == 1) {
                    System.out.print("* ");
                } else {
                    System.out.print(grid[i][j] + " ");
                }
            }
            System.out.println();
        }
    }
}
