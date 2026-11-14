package DAALab;

import java.util.Scanner;

public class MatrixChainMultiplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int dimensionCount = scanner.nextInt();
        int[] dimensions = new int[dimensionCount];
        for (int i = 0; i < dimensionCount; i++) {
            dimensions[i] = scanner.nextInt();
        }

        long[][] cost = new long[dimensionCount][dimensionCount];
        int[][] split = new int[dimensionCount][dimensionCount];

        for (int length = 2; length < dimensionCount; length++) {
            for (int i = 1; i + length - 1 < dimensionCount; i++) {
                int j = i + length - 1;
                cost[i][j] = Long.MAX_VALUE;

                for (int k = i; k < j; k++) {
                    long candidate = cost[i][k]
                            + cost[k + 1][j]
                            + (long) dimensions[i - 1] * dimensions[k] * dimensions[j];
                    if (candidate < cost[i][j]) {
                        cost[i][j] = candidate;
                        split[i][j] = k;
                    }
                }
            }
        }

        System.out.println(cost[1][dimensionCount - 1]);
        StringBuilder parenthesization = new StringBuilder();
        appendParenthesization(parenthesization, split, 1, dimensionCount - 1);
        System.out.println(parenthesization);

        scanner.close();
    }

    private static void appendParenthesization(
            StringBuilder output,
            int[][] split,
            int firstMatrix,
            int lastMatrix) {
        if (firstMatrix == lastMatrix) {
            output.append('M').append(firstMatrix);
            return;
        }

        int middle = split[firstMatrix][lastMatrix];
        output.append('(');
        appendParenthesization(output, split, firstMatrix, middle);
        appendParenthesization(output, split, middle + 1, lastMatrix);
        output.append(')');
    }
}
