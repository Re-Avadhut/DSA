package STS;

//Knight's Tour (faculty code: backtracking) + Warnsdorff's rule
//knight must visit every square of N x N board exactly once
//Warnsdorff's rule: always move to the unvisited square with the fewest onward moves
//backtracking: tc O(8^(N*N)) | Warnsdorff: tc ~O(N^2) | sc: O(N^2)
//closed tour: ends one knight move from start, otherwise open

public class Warnsdorff {
    static final int[] ROW_MOVES = { 2, 1, -1, -2, -2, -1, 1, 2 };
    static final int[] COL_MOVES = { 1, 2, 2, 1, -1, -2, -2, -1 };

    static boolean isSafe(int[][] board, int row, int col, int N) {
        return row >= 0 && row < N && col >= 0 && col < N && board[row][col] == -1;
    }

    static void printSolution(int[][] board) {
        for (int[] row : board) {
            for (int cell : row)
                System.out.printf("%3d", cell);
            System.out.println();
        }
        System.out.println();
    }

    // ---- faculty version: backtracking ----
    static boolean solveKnightTour(int N) {
        int[][] board = new int[N][N];
        for (int[] row : board)
            java.util.Arrays.fill(row, -1);
        board[0][0] = 0;
        if (solveUtil(board, 0, 0, 1, N)) {
            printSolution(board);
            return true;
        }
        System.out.println("No solution exists.");
        return false;
    }

    static boolean solveUtil(int[][] board, int row, int col, int moveCount, int N) {
        if (moveCount == N * N)
            return true;
        for (int i = 0; i < 8; i++) {
            int nextRow = row + ROW_MOVES[i];
            int nextCol = col + COL_MOVES[i];
            if (isSafe(board, nextRow, nextCol, N)) {
                board[nextRow][nextCol] = moveCount;
                if (solveUtil(board, nextRow, nextCol, moveCount + 1, N))
                    return true;
                board[nextRow][nextCol] = -1; // backtrack
            }
        }
        return false;
    }

    // ---- Warnsdorff's rule (greedy, no backtracking) ----
    static int degree(int[][] board, int row, int col, int N) {
        int count = 0;
        for (int i = 0; i < 8; i++)
            if (isSafe(board, row + ROW_MOVES[i], col + COL_MOVES[i], N))
                count++;
        return count;
    }

    static boolean warnsdorffTour(int N) {
        int[][] board = new int[N][N];
        for (int[] row : board)
            java.util.Arrays.fill(row, -1);
        int row = 0, col = 0;
        board[row][col] = 0;
        for (int move = 1; move < N * N; move++) {
            int minDeg = 9, nr = -1, nc = -1;
            for (int i = 0; i < 8; i++) {
                int tr = row + ROW_MOVES[i], tc = col + COL_MOVES[i];
                if (isSafe(board, tr, tc, N)) {
                    int d = degree(board, tr, tc, N);
                    if (d < minDeg) {
                        minDeg = d;
                        nr = tr;
                        nc = tc;
                    }
                }
            }
            if (nr == -1) { // stuck
                System.out.println("No solution exists.");
                return false;
            }
            row = nr;
            col = nc;
            board[row][col] = move;
        }
        printSolution(board);
        return true;
    }

    public static void main(String[] args) {
        int N = 8;
        solveKnightTour(N);
        warnsdorffTour(N);
    }
}
