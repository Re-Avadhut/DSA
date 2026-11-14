package DAALab;

import java.util.Scanner;

public class DeleteMaximumSumRow {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int rows = scanner.nextInt();
        int columns = scanner.nextInt();
        int[][] matrix = new int[rows][columns];

        int rowToDelete = 0;
        int maximumSum = Integer.MIN_VALUE;

        for (int i = 0; i < rows; i++) {
            int rowSum = 0;
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = scanner.nextInt();
                rowSum += matrix[i][j];
            }

            if (rowSum > maximumSum) {
                maximumSum = rowSum;
                rowToDelete = i;
            }
        }

        for (int i = 0; i < rows; i++) {
            if (i == rowToDelete) {
                continue;
            }

            for (int j = 0; j < columns; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        scanner.close();
    }
}
