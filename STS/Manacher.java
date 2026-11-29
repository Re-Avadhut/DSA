package STS;

//Manacher's Algorithm
//longest palindromic substring in linear time
//insert '#' so every palindrome is odd length: "aba" -> "#a#b#a#"
//P[i] = arm length around i in modified string = palindrome length in original
//mirror of i about c = 2*c - i
//tc: O(n) sc: O(n)

public class Manacher {
    static int manachersAlgorithm(String s, int N) {
        String str = getModifiedString(s, N);
        int len = (2 * N) + 1;
        int[] P = new int[len];
        int c = 0; // center of palindrome reaching furthest right
        int r = 0; // its right boundary
        int maxLen = 0;
        for (int i = 0; i < len; i++) {
            int mirror = (2 * c) - i;
            if (i < r)
                P[i] = Math.min(r - i, P[mirror]);
            // expand around i
            while (i + P[i] + 1 < len && i - P[i] - 1 >= 0
                    && str.charAt(i + P[i] + 1) == str.charAt(i - P[i] - 1))
                P[i]++;
            // palindrome at i goes past r -> new center
            if (i + P[i] > r) {
                c = i;
                r = i + P[i];
            }
            maxLen = Math.max(maxLen, P[i]);
        }
        return maxLen;
    }

    static String getModifiedString(String s, int N) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < N; i++)
            sb.append('#').append(s.charAt(i));
        sb.append('#');
        return sb.toString();
    }

    public static void main(String[] args) {
        String str = "abacabacabb";
        System.out.println(manachersAlgorithm(str, str.length()));
    }
}
