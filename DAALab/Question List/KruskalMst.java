package DAALab;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class KruskalMst {
    private static class Edge {
        private final int source;
        private final int destination;
        private final int weight;

        private Edge(int source, int destination, int weight) {
            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }
    }

    private static class DisjointSet {
        private final int[] parent;
        private final int[] rank;

        private DisjointSet(int size) {
            parent = new int[size];
            rank = new int[size];
            for (int i = 0; i < size; i++) {
                parent[i] = i;
            }
        }

        private int find(int value) {
            if (parent[value] != value) {
                parent[value] = find(parent[value]);
            }
            return parent[value];
        }

        private boolean union(int first, int second) {
            int firstRoot = find(first);
            int secondRoot = find(second);
            if (firstRoot == secondRoot) {
                return false;
            }

            if (rank[firstRoot] < rank[secondRoot]) {
                parent[firstRoot] = secondRoot;
            } else if (rank[firstRoot] > rank[secondRoot]) {
                parent[secondRoot] = firstRoot;
            } else {
                parent[secondRoot] = firstRoot;
                rank[firstRoot]++;
            }
            return true;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int vertices = scanner.nextInt();
        int edgesCount = scanner.nextInt();
        List<Edge> edges = new ArrayList<>();

        for (int i = 0; i < edgesCount; i++) {
            edges.add(new Edge(scanner.nextInt(), scanner.nextInt(), scanner.nextInt()));
        }

        edges.sort(Comparator.comparingInt(edge -> edge.weight));
        DisjointSet disjointSet = new DisjointSet(vertices);
        List<Edge> mst = new ArrayList<>();
        int minimumCost = 0;

        for (Edge edge : edges) {
            if (disjointSet.union(edge.source, edge.destination)) {
                mst.add(edge);
                minimumCost += edge.weight;
                if (mst.size() == vertices - 1) {
                    break;
                }
            }
        }

        System.out.println("Following are the edges in the constructed MST");
        for (Edge edge : mst) {
            System.out.println(edge.source + " -- " + edge.destination + " == " + edge.weight);
        }
        System.out.println("Minimum Cost Spanning Tree: " + minimumCost);

        scanner.close();
    }
}
