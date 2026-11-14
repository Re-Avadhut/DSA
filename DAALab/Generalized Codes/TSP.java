package DAALab;

import java.util.Arrays;

public class TSP {
    static int[][] cost;
    static long[][] dp;

    static long minimum(int[][] graph) {
        cost = graph;
        int n = graph.length;
        dp = new long[1 << n][n];
        for (long[] row : dp) Arrays.fill(row, -1);
        return solve(1, 0);
    }

    private static long solve(int mask, int current) {
        if (mask == (1 << cost.length) - 1) return cost[current][0];
        if (dp[mask][current] != -1) return dp[mask][current];

        long best = Long.MAX_VALUE;
        for (int next = 1; next < cost.length; next++)
            if ((mask & (1 << next)) == 0)
                best = Math.min(best, cost[current][next]
                        + solve(mask | (1 << next), next));
        return dp[mask][current] = best;
    }
}
