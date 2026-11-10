package DAALab;

import java.util.Scanner;

public class obst {
    static int minCost(int[] freq) {
        int n = freq.length;
        int[][] dp = new int[n][n];

        for (int i = 0; i < n; i++)
            dp[i][i] = freq[i];

        for (int len = 2; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1;
                int sum = 0;
                for (int k = i; k <= j; k++)
                    sum += freq[k];
                dp[i][j] = Integer.MAX_VALUE;
                for (int r = i; r <= j; r++) {
                    int leftCost = r > i ? dp[i][r - 1] : 0;
                    int rightCost = r < j ? dp[r + 1][j] : 0;
                    int curr = sum + leftCost + rightCost;

                    dp[i][j] = Math.min(dp[i][j], curr);
                }
            }
        }
        return n == 0 ? 0 : dp[0][n - 1];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] freq = new int[n];

        for (int i = 0; i < n; i++)
            sc.nextInt();
        for (int i = 0; i < n; i++)
            freq[i] = sc.nextInt();

        System.out.println("Minimum cost: " + minCost(freq));
    }
}
