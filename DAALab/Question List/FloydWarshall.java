package DAALab;

import java.util.Arrays;
import java.util.Scanner;

public class FloydWarshall {
    private static final int INF = 1_000_000_000;

    private static void printMatrix(StringBuilder output, int[][] matrix) {
        for (int[] row : matrix) {
            for (int value : row) {
                if (value >= INF) {
                    output.append("INF ");
                } else {
                    output.append(value).append(' ');
                }
            }
            output.append('\n');
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int[][] distances = new int[n][n];

        for (int[] row : distances) {
            Arrays.fill(row, INF);
        }
        for (int i = 0; i < n; i++) {
            distances[i][i] = 0;
        }

        for (int i = 0; i < m; i++) {
            int source = scanner.nextInt();
            int destination = scanner.nextInt();
            int weight = scanner.nextInt();
            distances[source][destination] = Math.min(distances[source][destination], weight);
            distances[destination][source] = Math.min(distances[destination][source], weight);
        }

        int[][] original = new int[n][n];
        for (int i = 0; i < n; i++) {
            original[i] = distances[i].clone();
        }

        for (int middle = 0; middle < n; middle++) {
            for (int source = 0; source < n; source++) {
                for (int destination = 0; destination < n; destination++) {
                    if (distances[source][middle] < INF
                            && distances[middle][destination] < INF) {
                        distances[source][destination] = Math.min(
                                distances[source][destination],
                                distances[source][middle] + distances[middle][destination]);
                    }
                }
            }
        }

        StringBuilder output = new StringBuilder();
        output.append("Original matrix\n");
        printMatrix(output, original);
        output.append('\n');
        output.append("Shortest path matrix\n");
        printMatrix(output, distances);
        System.out.print(output);

        scanner.close();
    }
}
