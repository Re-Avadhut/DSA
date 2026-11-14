package DAALab;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import java.util.Scanner;

public class EdgeDisjointPaths {
    private static int[][] capacity;
    private static int[] parent;

    private static boolean findAugmentingPath(int source, int sink) {
        Arrays.fill(parent, -1);
        boolean[] visited = new boolean[capacity.length];
        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(source);
        visited[source] = true;

        while (!queue.isEmpty()) {
            int current = queue.remove();
            for (int next = 0; next < capacity.length; next++) {
                if (!visited[next] && capacity[current][next] > 0) {
                    visited[next] = true;
                    parent[next] = current;
                    queue.add(next);
                }
            }
        }
        return visited[sink];
    }

    private static int maximumFlow(int source, int sink) {
        int flow = 0;
        while (findAugmentingPath(source, sink)) {
            int additionalFlow = Integer.MAX_VALUE;
            for (int current = sink; current != source; current = parent[current]) {
                additionalFlow = Math.min(
                        additionalFlow,
                        capacity[parent[current]][current]);
            }

            for (int current = sink; current != source; current = parent[current]) {
                int previous = parent[current];
                capacity[previous][current] -= additionalFlow;
                capacity[current][previous] += additionalFlow;
            }
            flow += additionalFlow;
        }
        return flow;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int edges = scanner.nextInt();
        capacity = new int[n][n];
        parent = new int[n];

        for (int i = 0; i < edges; i++) {
            int source = scanner.nextInt() - 1;
            int destination = scanner.nextInt() - 1;
            int edgeCapacity = scanner.nextInt();
            capacity[source][destination] += edgeCapacity;
        }

        System.out.println("Maximum Edge-Disjoint Paths: "
                + maximumFlow(0, n - 1));
        scanner.close();
    }
}
