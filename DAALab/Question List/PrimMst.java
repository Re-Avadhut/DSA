package DAALab;

import java.util.Arrays;
import java.util.Scanner;

public class PrimMst {
    private static final int INF = Integer.MAX_VALUE;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[][] graph = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                graph[i][j] = scanner.nextInt();
            }
        }

        int[] key = new int[n];
        int[] parent = new int[n];
        boolean[] used = new boolean[n];
        Arrays.fill(key, INF);
        Arrays.fill(parent, -1);
        key[0] = 0;

        for (int count = 0; count < n; count++) {
            int current = -1;
            for (int vertex = 0; vertex < n; vertex++) {
                if (!used[vertex]
                        && (current == -1 || key[vertex] < key[current])) {
                    current = vertex;
                }
            }

            if (current == -1 || key[current] == INF) {
                break;
            }

            used[current] = true;
            for (int vertex = 0; vertex < n; vertex++) {
                if (graph[current][vertex] > 0
                        && !used[vertex]
                        && graph[current][vertex] < key[vertex]) {
                    key[vertex] = graph[current][vertex];
                    parent[vertex] = current;
                }
            }
        }

        int[][] spanningTree = new int[n][n];
        int totalCost = 0;
        for (int vertex = 1; vertex < n; vertex++) {
            if (parent[vertex] != -1) {
                spanningTree[parent[vertex]][vertex] = graph[parent[vertex]][vertex];
                spanningTree[vertex][parent[vertex]] = graph[parent[vertex]][vertex];
                totalCost += graph[parent[vertex]][vertex];
            }
        }

        System.out.println("Spanning Tree Matrix:");
        for (int[] row : spanningTree) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
        System.out.println("Total Cost: " + totalCost);

        scanner.close();
    }
}
