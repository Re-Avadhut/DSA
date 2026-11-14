package DAALab;

import java.util.Arrays;

public class Dijkstra {
    static int[] shortest(int[][] graph, int source) {
        int n = graph.length, inf = Integer.MAX_VALUE / 2;
        int[] distance = new int[n];
        boolean[] used = new boolean[n];
        Arrays.fill(distance, inf);
        distance[source] = 0;

        for (int count = 0; count < n; count++) {
            int u = -1;
            for (int v = 0; v < n; v++)
                if (!used[v] && (u == -1 || distance[v] < distance[u])) u = v;
            if (u == -1 || distance[u] == inf) break;
            used[u] = true;
            for (int v = 0; v < n; v++)
                if (graph[u][v] > 0 && distance[u] + graph[u][v] < distance[v])
                    distance[v] = distance[u] + graph[u][v];
        }
        return distance;
    }
}
