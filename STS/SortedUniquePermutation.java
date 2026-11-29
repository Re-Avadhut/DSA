package STS;

import java.util.*;

//Sorted Unique Permutations
//print all distinct permutations in lexicographic order (string may repeat chars)
//total = n! / (a! * b! * ...)   (a, b = counts of repeated chars)
//next permutation: find dip from right -> swap with smallest bigger in tail -> sort tail
//tc: O(n * total) sc: O(n)

public class SortedUniquePermutation {
    static long factorial(int n) {
        long f = 1;
        for (int i = 2; i <= n; i++)
            f *= i;
        return f;
    }

    static void print(char[] temp) {
        System.out.println(new String(temp));
    }

    // n! / (product of factorials of repeated character counts)
    static long calculateTotal(char[] temp, int n) {
        long f = factorial(n);
        HashMap<Character, Integer> hm = new HashMap<>();
        for (char ch : temp)
            hm.put(ch, hm.getOrDefault(ch, 0) + 1);
        for (int x : hm.values())
            if (x > 1)
                f /= factorial(x);
        return f;
    }

    static void nextPermutation(char[] temp) {
        // position 'i-1' = first char (from right) smaller than its successor
        int i;
        for (i = temp.length - 1; i > 0; i--)
            if (temp[i] > temp[i - 1])
                break;
        // smallest char after 'i-1' that is greater than temp[i-1]
        int min = i;
        for (int j = i + 1; j < temp.length; j++)
            if (temp[j] < temp[min] && temp[j] > temp[i - 1])
                min = j;
        char t = temp[i - 1];
        temp[i - 1] = temp[min];
        temp[min] = t;
        Arrays.sort(temp, i, temp.length);
        print(temp);
    }

    static void printAllPermutations(String s) {
        char temp[] = s.toCharArray();
        Arrays.sort(temp);
        print(temp);
        long total = calculateTotal(temp, temp.length);
        for (long i = 1; i < total; i++)
            nextPermutation(temp);
    }

    public static void main(String[] args) {
        printAllPermutations("AAB");
    }
}
