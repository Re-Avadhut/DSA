package STS;

import java.util.*;

//Weighted Substring
//count distinct substrings of P whose weight sum <= K
//Q[i] = weight digit of the letter ('a' + i)
//tc: O(n^2) substrings (substring copy makes it ~O(n^3)) sc: O(n^2)

public class WeightedSubstring {
    static int distinctSubString(String P, String Q, int K, int N) {
        HashSet<String> S = new HashSet<>();
        for (int i = 0; i < N; ++i) {
            int sum = 0;
            for (int j = i; j < N; ++j) {
                sum += Q.charAt(P.charAt(j) - 'a') - '0';
                if (sum > K)
                    break; // weights are non-negative, longer only gets heavier
                S.add(P.substring(i, j + 1));
            }
        }
        return S.size();
    }

    public static void main(String[] args) {
        String P = "ababab";
        String Q = "12345678912345678912345678";
        int K = 5;
        System.out.println("Output: " + distinctSubString(P, Q, K, P.length()));
    }
}
