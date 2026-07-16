# Maze Solver

## Project Introduction
Maze Solver is a command-line Java program that finds paths through a maze using recursion and backtracking. The maze is represented by a 2D integer array where `0` is a blocked cell and `1` is an open path. The program can use a sample maze or accept a custom maze from the user.

## Algorithm
1. Start at the top-left cell `(0,0)`.
2. Check four possible moves: up, down, left, and right.
3. Move only into open, valid cells that have not been visited.
4. Continue exploring until reaching the destination `(N-1, M-1)`.
5. Use backtracking to explore all possible routes and avoid dead ends.

## Recursion Explanation
Recursion is used to explore each cell by calling the same solving method for the next position. Each recursive call represents moving into a new cell. When a cell is no longer part of a valid path, the algorithm returns to the previous cell and tries another direction.

## Backtracking Explanation
Backtracking is the process of undoing a move when it does not lead to a destination. The algorithm marks the current cell as visited and proceeds. If the destination is not reached, it unmarks the cell and tries a different path. This ensures that every possible path is explored without revisiting cells.

## Time Complexity
The worst-case time complexity is O(4^(N*M)) because each cell can branch into up to four directions. This is a theoretical upper bound for exploring all possible simple paths.

## Space Complexity
The space complexity is O(N*M) due to the visited matrix and the recursion stack. The solution path and visited state both require storage proportional to the maze size.

## How to Run
1. Open a terminal.
2. Navigate to the `MazeSolver` project folder.
3. Compile the files:
   ```bash
   javac Main.java Maze.java MazeSolver.java InputHelper.java
   ```
4. Run the program:
   ```bash
   java Main
   ```

## Sample Input
Choose option `1` for the sample maze.

Sample maze:
```
1 0 1 1 1
1 1 1 0 1
0 1 0 1 1
1 1 1 1 0
0 0 0 1 1
```

## Sample Output
```
Maze Solver - Recursion and Backtracking

Menu:
1. Use sample maze
2. Enter custom maze
3. Exit
Enter your choice: 1
Original Maze:
1 0 1 1 1
1 1 1 0 1
0 1 0 1 1
1 1 1 1 0
0 0 0 1 1

Solved Maze (one valid path marked with '*'):
* 0 1 1 1
* * 1 0 1
0 * 0 1 1
0 * * * 0
0 0 0 * *

Total possible paths: 2
Execution Time: 0.250 ms
```
