package DAALab;

import java.util.Arrays;
import java.util.Scanner;

public class RechargeTsp {
    private static final int INF = Integer.MAX_VALUE / 4;

    private static int n;
    private static int[][] distances;
    private static int[][] dp;
    private static int[][] nextVertex;
    private static int allVisited;

    private static int minimumDistance(int mask, int current) {
        if (mask == allVisited) {
            return distances[current][0];
        }

        if (dp[mask][current] != -1) {
            return dp[mask][current];
        }

        int best = INF;
        for (int next = n - 1; next >= 1; next--) {
            if ((mask & (1 << next)) == 0) {
                int candidate = distances[current][next]
                        + minimumDistance(mask | (1 << next), next);
                if (candidate < best) {
                    best = candidate;
                    nextVertex[mask][current] = next;
                }
            }
        }

        dp[mask][current] = best;
        return best;
    }

    private static void appendStation(StringBuilder route, int station, int rechargeStation) {
        route.append(station + 1);
        if (station == rechargeStation) {
            route.append(" (Recharge)");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        n = scanner.nextInt();
        distances = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                distances[i][j] = scanner.nextInt();
            }
        }

        int rechargeStation = scanner.nextInt() - 1;
        allVisited = (1 << n) - 1;
        dp = new int[1 << n][n];
        nextVertex = new int[1 << n][n];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        for (int[] row : nextVertex) {
            Arrays.fill(row, -1);
        }

        int minimumDistance = minimumDistance(1, 0);
        StringBuilder route = new StringBuilder();
        int mask = 1;
        int current = 0;

        appendStation(route, current, rechargeStation);
        while (mask != allVisited) {
            int next = nextVertex[mask][current];
            route.append(" -> ");
            appendStation(route, next, rechargeStation);
            mask |= 1 << next;
            current = next;
        }
        route.append(" -> 1");

        System.out.println("Optimal survey route: " + route);
        System.out.println("Minimum distance: " + minimumDistance);

        scanner.close();
    }
}
