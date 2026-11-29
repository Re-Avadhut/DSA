package STS;

import java.util.*;

//Josephus Problem
//n people in a circle, every k-th person is killed, find the safe position
//recurrence: J(1, k) = 1, J(n, k) = (J(n-1, k) + k - 1) % n + 1
//k = 2 shortcut: n = 2^m + L -> J = 2L + 1

public class Josephus {
    // Approach 1: list simulation | tc: O(n^2) sc: O(n)
    static int josephusList(int n, int k) {
        List<Integer> people = new ArrayList<>();
        for (int i = 1; i <= n; i++)
            people.add(i);
        int idx = 0;
        while (people.size() > 1) {
            idx = (idx + k - 1) % people.size();
            people.remove(idx);
        }
        return people.get(0);
    }

    // Approach 2: iterative with alive/dead array | tc: O(n^2) sc: O(n)
    static int josephusArray(int n, int k) {
        k--;
        int[] arr = new int[n];
        Arrays.fill(arr, 1); // 1 = alive
        int cnt = 0, cut = 0, num = 1;
        while (cnt < n - 1) {
            while (num <= k) {
                cut = (cut + 1) % n;
                if (arr[cut] == 1)
                    num++;
            }
            num = 1;
            arr[cut] = 0; // kill
            cnt++;
            cut = (cut + 1) % n;
            while (arr[cut] == 0) // move to next alive person
                cut = (cut + 1) % n;
        }
        return cut + 1;
    }

    // Approach 3: linear time, constant space | tc: O(n) sc: O(1)
    static int josephusLinear(int n, int k) {
        int ans = 0;
        for (int i = 1; i <= n; i++)
            ans = (ans + k) % i;
        return ans + 1;
    }

    // Recursive | tc: O(n) sc: O(n)
    static int josephusRec(int n, int k) {
        if (n == 1)
            return 1;
        return (josephusRec(n - 1, k) + k - 1) % n + 1;
    }

    public static void main(String[] args) {
        int n = 7, k = 3;
        System.out.println("The safe position is: " + josephusList(n, k));
        System.out.println("The safe position is: " + josephusArray(n, k));
        System.out.println("The safe position is: " + josephusLinear(n, k));
        System.out.println("The safe position is: " + josephusRec(n, k));
    }
}
