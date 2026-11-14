package DAALab;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class LCS {
    private static String a, b;
    private static int[][] dp;
    private static final Map<Long, Set<String>> memo = new HashMap<>();

    static Set<String> all(String first, String second) {
        a = first;
        b = second;
        dp = new int[a.length() + 1][b.length() + 1];
        memo.clear();
        for (int i = 1; i <= a.length(); i++)
            for (int j = 1; j <= b.length(); j++)
                dp[i][j] = a.charAt(i - 1) == b.charAt(j - 1)
                        ? dp[i - 1][j - 1] + 1
                        : Math.max(dp[i - 1][j], dp[i][j - 1]);
        return build(a.length(), b.length());
    }

    private static Set<String> build(int i, int j) {
        if (i == 0 || j == 0) return new TreeSet<>(Set.of(""));
        long key = ((long) i << 32) | j;
        if (memo.containsKey(key)) return memo.get(key);

        Set<String> result = new TreeSet<>();
        if (a.charAt(i - 1) == b.charAt(j - 1)) {
            for (String s : build(i - 1, j - 1)) result.add(s + a.charAt(i - 1));
        } else {
            if (dp[i - 1][j] == dp[i][j]) result.addAll(build(i - 1, j));
            if (dp[i][j - 1] == dp[i][j]) result.addAll(build(i, j - 1));
        }
        memo.put(key, result);
        return result;
    }
}
