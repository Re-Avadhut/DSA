package DAALab;

import java.util.Scanner;

public class ObstAfterDeletion {
    private static long minimumCost(int[] frequencies) {
        int n = frequencies.length;
        if (n == 0) {
            return 0;
        }

        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + frequencies[i];
        }

        long[][] cost = new long[n][n];
        for (int length = 1; length <= n; length++) {
            for (int left = 0; left + length <= n; left++) {
                int right = left + length - 1;
                long sum = prefix[right + 1] - prefix[left];
                cost[left][right] = Long.MAX_VALUE;

                for (int root = left; root <= right; root++) {
                    long leftCost = root > left ? cost[left][root - 1] : 0;
                    long rightCost = root < right ? cost[root + 1][right] : 0;
                    cost[left][right] = Math.min(cost[left][right], sum + leftCost + rightCost);
                }
            }
        }
        return cost[0][n - 1];
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] keys = new int[n];
        int[] frequencies = new int[n];

        for (int i = 0; i < n; i++) {
            keys[i] = scanner.nextInt();
        }
        for (int i = 0; i < n; i++) {
            frequencies[i] = scanner.nextInt();
        }

        int keyToDelete = scanner.nextInt();
        int deletedIndex = -1;
        for (int i = 0; i < n; i++) {
            if (keys[i] == keyToDelete) {
                deletedIndex = i;
                break;
            }
        }

        if (deletedIndex == -1) {
            System.out.println("Key not found in the OBST");
            scanner.close();
            return;
        }

        int[] remainingFrequencies = new int[n - 1];
        for (int i = 0, target = 0; i < n; i++) {
            if (i != deletedIndex) {
                remainingFrequencies[target++] = frequencies[i];
            }
        }

        System.out.println("Cost of Optimal BST after deleting the key is "
                + minimumCost(remainingFrequencies));
        scanner.close();
    }
}
