package STS;

//Maze Solving (Rat in a Maze) - Backtracking
//N x N maze, 1 = open, 0 = blocked, go from (0,0) to (N-1,N-1)
//mark cell -> try down, right, up, left -> unmark if none works (backtrack)
//tc: O(4^(N*N)) worst sc: O(N*N)

public class RatMaze {
    static int N;

    static void printSolution(int[][] sol) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++)
                System.out.print(" " + sol[i][j] + " ");
            System.out.println();
        }
    }

    // sol[x][y] == 0 check stops the rat from walking in circles
    static boolean isSafe(int[][] maze, int x, int y, int[][] sol) {
        return x >= 0 && x < N && y >= 0 && y < N && maze[x][y] == 1 && sol[x][y] == 0;
    }

    static boolean solveMaze(int[][] maze) {
        int[][] sol = new int[N][N];
        if (!solveMazeUtil(maze, 0, 0, sol)) {
            System.out.println("Solution doesn't exist");
            return false;
        }
        printSolution(sol);
        return true;
    }

    static boolean solveMazeUtil(int[][] maze, int x, int y, int[][] sol) {
        if (x == N - 1 && y == N - 1 && maze[x][y] == 1) {
            sol[x][y] = 1;
            return true;
        }
        if (isSafe(maze, x, y, sol)) {
            sol[x][y] = 1;
            if (solveMazeUtil(maze, x + 1, y, sol) // down
                    || solveMazeUtil(maze, x, y + 1, sol) // right
                    || solveMazeUtil(maze, x - 1, y, sol) // up
                    || solveMazeUtil(maze, x, y - 1, sol)) // left
                return true;
            sol[x][y] = 0; // backtrack
        }
        return false;
    }

    public static void main(String[] args) {
        int maze[][] = { { 1, 0, 0, 0 },
                         { 1, 1, 0, 1 },
                         { 0, 1, 0, 0 },
                         { 1, 1, 1, 1 } };
        N = maze.length;
        solveMaze(maze);
    }
}
