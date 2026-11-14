package DAALab;

public class OBST {
    static long cost(int[] frequency) {
        int n = frequency.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] + frequency[i];

        long[][] dp = new long[n][n];
        for (int length = 1; length <= n; length++)
            for (int left = 0; left + length <= n; left++) {
                int right = left + length - 1;
                dp[left][right] = Long.MAX_VALUE;
                long sum = prefix[right + 1] - prefix[left];
                for (int root = left; root <= right; root++) {
                    long leftCost = root == left ? 0 : dp[left][root - 1];
                    long rightCost = root == right ? 0 : dp[root + 1][right];
                    dp[left][right] = Math.min(dp[left][right], sum + leftCost + rightCost);
                }
            }
        return n == 0 ? 0 : dp[0][n - 1];
    }

    static long costAfterDeleting(int[] keys, int[] frequency, int key) {
        int remove = -1;
        for (int i = 0; i < keys.length; i++)
            if (keys[i] == key) {
                remove = i;
                break;
            }
        if (remove == -1) return -1;

        int[] remaining = new int[frequency.length - 1];
        for (int i = 0, j = 0; i < frequency.length; i++)
            if (i != remove) remaining[j++] = frequency[i];
        return cost(remaining);
    }
}
