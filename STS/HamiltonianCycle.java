package STS;

import java.util.*;

//Hamiltonian Cycle - Backtracking
//cycle visiting every vertex exactly once and returning to the start
//add vertex if adjacent to previous & not already in path, else backtrack
//at the end check edge from last vertex back to vertex 0
//tc: O(N!) sc: O(N)  |  NP-complete

public class HamiltonianCycle {
    private int V, pathCount;
    private int[] path;
    private int[][] graph;

    public void findHamiltonianCycle(int[][] g) {
        V = g.length;
        graph = g;
        path = new int[V];
        Arrays.fill(path, -1);
        path[0] = 0;
        pathCount = 1;
        if (solve(0)) {
            System.out.println("Solution found");
            display();
        } else
            System.out.println("No solution");
    }

    public boolean solve(int vertex) {
        if (pathCount == V)
            return graph[vertex][0] == 1; // edge back to start?
        for (int v = 0; v < V; v++) {
            if (graph[vertex][v] == 1 && !isPresent(v)) {
                path[pathCount++] = v;
                if (solve(v))
                    return true;
                path[--pathCount] = -1; // backtrack
            }
        }
        return false;
    }

    public boolean isPresent(int v) {
        for (int i = 0; i < pathCount; i++)
            if (path[i] == v)
                return true;
        return false;
    }

    public void display() {
        System.out.print("Path : ");
        for (int i = 0; i <= V; i++)
            System.out.print(path[i % V] + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        int[][] graph = { { 0, 1, 0, 1, 1, 0, 0, 0 },
                          { 1, 0, 1, 0, 0, 1, 0, 0 },
                          { 0, 1, 0, 1, 0, 0, 1, 0 },
                          { 1, 0, 1, 0, 0, 0, 0, 1 },
                          { 1, 0, 0, 0, 0, 1, 0, 1 },
                          { 0, 1, 0, 0, 1, 0, 1, 0 },
                          { 0, 0, 1, 0, 0, 1, 0, 1 },
                          { 0, 0, 0, 1, 1, 0, 1, 0 } };
        new HamiltonianCycle().findHamiltonianCycle(graph);
    }
}
