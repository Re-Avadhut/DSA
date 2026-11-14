package DAALab;

import java.util.Arrays;

public class Kruskal {
    static class Edge {
        int u, v, weight;
        Edge(int u, int v, int weight) {
            this.u = u;
            this.v = v;
            this.weight = weight;
        }
    }

    static Edge[] mst(int vertices, Edge[] edges) {
        Arrays.sort(edges, (a, b) -> Integer.compare(a.weight, b.weight));
        int[] parent = new int[vertices];
        for (int i = 0; i < vertices; i++) parent[i] = i;

        Edge[] result = new Edge[vertices - 1];
        int used = 0;
        for (Edge edge : edges) {
            int a = find(parent, edge.u), b = find(parent, edge.v);
            if (a == b) continue;
            parent[a] = b;
            result[used++] = edge;
            if (used == result.length) break;
        }
        return result;
    }

    private static int find(int[] parent, int x) {
        return parent[x] == x ? x : (parent[x] = find(parent, parent[x]));
    }
}
