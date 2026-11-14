package DAALab;

public class MatrixChain {
    private static int[][] split;

    static long cost(int[] dimensions) {
        int n = dimensions.length;
        long[][] dp = new long[n][n];
        split = new int[n][n];
        for (int length = 2; length < n; length++)
            for (int i = 1; i + length - 1 < n; i++) {
                int j = i + length - 1;
                dp[i][j] = Long.MAX_VALUE;
                for (int k = i; k < j; k++) {
                    long value = dp[i][k] + dp[k + 1][j]
                            + (long) dimensions[i - 1] * dimensions[k] * dimensions[j];
                    if (value < dp[i][j]) {
                        dp[i][j] = value;
                        split[i][j] = k;
                    }
                }
            }
        return dp[1][n - 1];
    }

    static String order(int first, int last) {
        if (first == last) return "M" + first;
        int middle = split[first][last];
        return "(" + order(first, middle) + order(middle + 1, last) + ")";
    }
}
