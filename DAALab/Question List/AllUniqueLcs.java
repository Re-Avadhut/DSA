package DAALab;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class AllUniqueLcs {
    private static String first;
    private static String second;
    private static int[][] lengths;
    private static final Map<Long, Set<String>> memo = new TreeMap<>();

    private static Set<String> buildSequences(int i, int j) {
        if (i == 0 || j == 0) {
            Set<String> empty = new TreeSet<>();
            empty.add("");
            return empty;
        }

        long key = ((long) i << 32) | (j & 0xffffffffL);
        Set<String> cached = memo.get(key);
        if (cached != null) {
            return cached;
        }

        Set<String> result = new TreeSet<>();
        if (first.charAt(i - 1) == second.charAt(j - 1)) {
            for (String sequence : buildSequences(i - 1, j - 1)) {
                result.add(sequence + first.charAt(i - 1));
            }
        } else {
            if (lengths[i - 1][j] == lengths[i][j]) {
                result.addAll(buildSequences(i - 1, j));
            }
            if (lengths[i][j - 1] == lengths[i][j]) {
                result.addAll(buildSequences(i, j - 1));
            }
        }

        memo.put(key, result);
        return result;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        first = reader.readLine();
        second = reader.readLine();
        if (first == null) {
            first = "";
        }
        if (second == null) {
            second = "";
        }

        lengths = new int[first.length() + 1][second.length() + 1];
        for (int i = 1; i <= first.length(); i++) {
            for (int j = 1; j <= second.length(); j++) {
                if (first.charAt(i - 1) == second.charAt(j - 1)) {
                    lengths[i][j] = lengths[i - 1][j - 1] + 1;
                } else {
                    lengths[i][j] = Math.max(lengths[i - 1][j], lengths[i][j - 1]);
                }
            }
        }

        Set<String> sequences = buildSequences(first.length(), second.length());
        System.out.println(String.join(" ", sequences));
        System.out.println("The length of the Longest Common Subsequence is: "
                + lengths[first.length()][second.length()]);
    }
}
