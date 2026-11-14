package DAALab;

import java.util.Scanner;

public class OptimalBstCost {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] frequencies = new int[n];
        for (int i = 0; i < n; i++) {
            frequencies[i] = scanner.nextInt();
        }

        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + frequencies[i];
        }

        long[][] cost = new long[n][n];
        for (int length = 1; length <= n; length++) {
            for (int left = 0; left + length <= n; left++) {
                int right = left + length - 1;
                long rangeFrequency = prefix[right + 1] - prefix[left];
                cost[left][right] = Long.MAX_VALUE;

                for (int root = left; root <= right; root++) {
                    long leftCost = root > left ? cost[left][root - 1] : 0;
                    long rightCost = root < right ? cost[root + 1][right] : 0;
                    cost[left][right] = Math.min(
                            cost[left][right],
                            rangeFrequency + leftCost + rightCost);
                }
            }
        }

        System.out.println("Total search cost: " + cost[0][n - 1]);
        scanner.close();
    }
}
