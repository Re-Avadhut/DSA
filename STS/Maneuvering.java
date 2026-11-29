package STS;

//Maneuvering a Cave
//count paths from top-left to bottom-right of m x n grid, moving only right or down
//paths(i, j) = paths(i-1, j) + paths(i, j-1), first row & first column = 1
//formula: C(m+n-2, m-1)
//recursion: exponential | 2D DP: tc O(m*n) sc O(m*n) | 1D DP: tc O(m*n) sc O(n)

public class Maneuvering {
    // Solution 1: recursion
    static int numberOfPathsRec(int m, int n) {
        if (m == 1 || n == 1)
            return 1;
        return numberOfPathsRec(m - 1, n) + numberOfPathsRec(m, n - 1);
        // + numberOfPathsRec(m - 1, n - 1); if diagonal moves allowed
    }

    // Solution 2: DP tabulation (bottom up)
    static int numberOfPathsDP(int m, int n) {
        int count[][] = new int[m][n];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                count[i][j] = (i == 0 || j == 0) ? 1 : count[i - 1][j] + count[i][j - 1];
                // + count[i - 1][j - 1]; if diagonal moves allowed
        return count[m - 1][n - 1];
    }

    // Solution 3: space optimized 1D DP
    static int numberOfPaths1D(int m, int n) {
        int[] dp = new int[n];
        dp[0] = 1;
        for (int i = 0; i < m; i++)
            for (int j = 1; j < n; j++)
                dp[j] += dp[j - 1]; // above (old dp[j]) + left (dp[j-1])
        return dp[n - 1];
    }

    public static void main(String[] args) {
        int m = 3, n = 3;
        System.out.println(numberOfPathsRec(m, n));
        System.out.println(numberOfPathsDP(m, n));
        System.out.println(numberOfPaths1D(m, n));
    }
}
