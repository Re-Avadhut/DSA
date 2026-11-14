package DAALab;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

public class MaxFlow {
    static int maxFlow(int[][] capacity, int source, int sink) {
        int n = capacity.length, flow = 0;
        int[] parent = new int[n];

        while (bfs(capacity, source, sink, parent)) {
            int add = Integer.MAX_VALUE;
            for (int v = sink; v != source; v = parent[v])
                add = Math.min(add, capacity[parent[v]][v]);
            for (int v = sink; v != source; v = parent[v]) {
                int u = parent[v];
                capacity[u][v] -= add;
                capacity[v][u] += add;
            }
            flow += add;
        }
        return flow;
    }

    private static boolean bfs(int[][] capacity, int source, int sink, int[] parent) {
        Arrays.fill(parent, -1);
        boolean[] seen = new boolean[capacity.length];
        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(source);
        seen[source] = true;
        while (!queue.isEmpty()) {
            int u = queue.remove();
            for (int v = 0; v < capacity.length; v++)
                if (!seen[v] && capacity[u][v] > 0) {
                    seen[v] = true;
                    parent[v] = u;
                    queue.add(v);
                }
        }
        return seen[sink];
    }
}
