package DAALab;

import java.util.Scanner;

class nqueens {
    static int n, count;
    static int[] queenColumn;

    static boolean safe(int row, int column) {
        for (int previousRow = 0; previousRow < row; previousRow++) {
            int previousColumn = queenColumn[previousRow];
            if (previousColumn == column
                    || Math.abs(previousColumn - column) == row - previousRow) {
                return false;
            }
        }
        return true;
    }

    static void solve(int row) {
        if (row == n) {
            printBoard();
            count++;
            return;
        }

        for (int column = 0; column < n; column++) {
            if (safe(row, column)) {
                queenColumn[row] = column;
                solve(row + 1);
            }
        }
    }

    static void printBoard() {
        for (int row = 0; row < n; row++) {
            for (int column = 0; column < n; column++) {
                System.out.print(queenColumn[row] == column ? "Q " : ". ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        n = scanner.nextInt();
        queenColumn = new int[n];
        solve(0);
        System.out.println("Total solutions: " + count);
        scanner.close();
    }
}
