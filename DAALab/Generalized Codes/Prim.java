package DAALab;

import java.util.Arrays;

public class Prim {
    static int[][] mst(int[][] graph) {
        int n = graph.length, inf = Integer.MAX_VALUE;
        int[] key = new int[n], parent = new int[n];
        boolean[] used = new boolean[n];
        Arrays.fill(key, inf);
        Arrays.fill(parent, -1);
        key[0] = 0;

        for (int count = 0; count < n; count++) {
            int u = -1;
            for (int v = 0; v < n; v++)
                if (!used[v] && (u == -1 || key[v] < key[u])) u = v;
            if (u == -1 || key[u] == inf) break;
            used[u] = true;
            for (int v = 0; v < n; v++)
                if (graph[u][v] > 0 && !used[v] && graph[u][v] < key[v]) {
                    key[v] = graph[u][v];
                    parent[v] = u;
                }
        }

        int[][] result = new int[n][n];
        for (int v = 1; v < n; v++)
            if (parent[v] != -1) {
                result[v][parent[v]] = result[parent[v]][v] = graph[v][parent[v]];
            }
        return result;
    }
}
