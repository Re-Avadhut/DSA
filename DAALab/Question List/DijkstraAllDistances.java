package DAALab;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

public class DijkstraAllDistances {
    private static final long INF = Long.MAX_VALUE / 4;

    private static class Edge {
        private final int destination;
        private final int weight;

        private Edge(int destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }
    }

    private static class State implements Comparable<State> {
        private final int vertex;
        private final long distance;

        private State(int vertex, long distance) {
            this.vertex = vertex;
            this.distance = distance;
        }

        @Override
        public int compareTo(State other) {
            return Long.compare(distance, other.distance);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();

        List<List<Edge>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            int source = scanner.nextInt();
            int destination = scanner.nextInt();
            int weight = scanner.nextInt();
            graph.get(source).add(new Edge(destination, weight));
        }

        int source = scanner.nextInt();
        long[] distances = new long[n];
        Arrays.fill(distances, INF);
        distances[source] = 0;

        PriorityQueue<State> queue = new PriorityQueue<>();
        queue.add(new State(source, 0));

        while (!queue.isEmpty()) {
            State current = queue.poll();
            if (current.distance != distances[current.vertex]) {
                continue;
            }

            for (Edge edge : graph.get(current.vertex)) {
                long candidate = current.distance + edge.weight;
                if (candidate < distances[edge.destination]) {
                    distances[edge.destination] = candidate;
                    queue.add(new State(edge.destination, candidate));
                }
            }
        }

        for (int vertex = 0; vertex < n; vertex++) {
            if (vertex == source) {
                continue;
            }
            if (distances[vertex] == INF) {
                System.out.println("City " + vertex + ": Not reachable");
            } else {
                System.out.println("City " + vertex + ": " + distances[vertex] + " units");
            }
        }

        scanner.close();
    }
}
