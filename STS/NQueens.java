package STS;

import java.util.*;

//N-Queens Problem - Backtracking
//place N queens on N x N board so no two share a row, column or diagonal
//place column by column, only check left side: same row, upper-left, lower-left
//optimization: row + col constant on "/" diagonal, row - col constant on "\" diagonal
//tc: O(N!) sc: O(N^2)  |  no solution for N = 2, 3

public class NQueens {
    static void printSolution(char[][] board, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++)
                System.out.print(" " + board[i][j] + " ");
            System.out.println();
        }
    }

    static boolean isSafe(char[][] board, int row, int col, int n) {
        for (int d = 1; d <= col; d++) {
            if (board[row][col - d] == 'Q') // same row, left side
                return false;
            if (row - d >= 0 && board[row - d][col - d] == 'Q') // upper-left diagonal
                return false;
            if (row + d < n && board[row + d][col - d] == 'Q') // lower-left diagonal
                return false;
        }
        return true;
    }

    static boolean solveNQueens(char[][] board, int col, int n) {
        if (col >= n)
            return true;
        for (int i = 0; i < n; i++) {
            if (isSafe(board, i, col, n)) {
                board[i][col] = 'Q';
                if (solveNQueens(board, col + 1, n))
                    return true;
                board[i][col] = '-'; // backtrack
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int n = 4;
        char[][] board = new char[n][n];
        for (char[] row : board)
            Arrays.fill(row, '-');
        if (solveNQueens(board, 0, n))
            printSolution(board, n);
        else
            System.out.println("Solution does not exist");
    }
}
