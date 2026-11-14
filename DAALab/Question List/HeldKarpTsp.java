package DAALab;

import java.util.Arrays;
import java.util.Scanner;

public class HeldKarpTsp {
    private static final long UNCOMPUTED = -1;
    private static int n;
    private static int[][] costs;
    private static long[][] dp;

    private static long minimumCost(int mask, int current) {
        if (mask == (1 << n) - 1) {
            return costs[current][0];
        }
        if (dp[mask][current] != UNCOMPUTED) {
            return dp[mask][current];
        }

        long best = Long.MAX_VALUE;
        for (int next = 1; next < n; next++) {
            if ((mask & (1 << next)) == 0) {
                best = Math.min(
                        best,
                        costs[current][next]
                                + minimumCost(mask | (1 << next), next));
            }
        }
        dp[mask][current] = best;
        return best;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        n = scanner.nextInt();
        costs = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                costs[i][j] = scanner.nextInt();
            }
        }

        dp = new long[1 << n][n];
        for (long[] row : dp) {
            Arrays.fill(row, UNCOMPUTED);
        }

        System.out.println("Minimum Cost is: " + minimumCost(1, 0));
        scanner.close();
    }
}
