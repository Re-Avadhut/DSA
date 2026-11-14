package DAALab;

import java.util.Arrays;

public class RechargeTSP {
    private static int[][] cost, next;
    private static long[][] dp;

    static String route(int[][] graph, int rechargeStation) {
        cost = graph;
        int n = graph.length, all = (1 << n) - 1;
        dp = new long[1 << n][n];
        next = new int[1 << n][n];
        for (long[] row : dp) Arrays.fill(row, -1);
        for (int[] row : next) Arrays.fill(row, -1);
        solve(1, 0);

        StringBuilder result = new StringBuilder("1");
        if (rechargeStation == 0) result.append(" (Recharge)");
        int mask = 1, current = 0;
        while (mask != all) {
            current = next[mask][current];
            mask |= 1 << current;
            result.append(" -> ").append(current + 1);
            if (current == rechargeStation) result.append(" (Recharge)");
        }
        return result.append(" -> 1").toString();
    }

    private static long solve(int mask, int current) {
        if (mask == (1 << cost.length) - 1) return cost[current][0];
        if (dp[mask][current] != -1) return dp[mask][current];
        long best = Long.MAX_VALUE;
        for (int v = cost.length - 1; v > 0; v--)
            if ((mask & (1 << v)) == 0) {
                long value = cost[current][v] + solve(mask | (1 << v), v);
                if (value < best) {
                    best = value;
                    next[mask][current] = v;
                }
            }
        return dp[mask][current] = best;
    }
}
