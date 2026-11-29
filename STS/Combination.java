package STS;

import java.util.*;

//Combinations
//print all combinations of r elements from an array of size n
//count = nCr = n! / (r! * (n-r)!)
//Technique 1: fix elements one by one (sort + skip to avoid duplicates)
//Technique 2: include / exclude each element (Pascal's identity)
//tc: O(nCr * r) sc: O(r)

public class Combination {
    // Technique 1
    static void combinationUtil(int arr[], int data[], int start, int end, int index, int r) {
        if (index == r) {
            for (int j = 0; j < r; j++)
                System.out.print(data[j] + " ");
            System.out.println();
            return;
        }
        // end - i + 1 >= r - index : enough elements left to fill data
        for (int i = start; i <= end && end - i + 1 >= r - index; i++) {
            data[index] = arr[i];
            combinationUtil(arr, data, i + 1, end, index + 1, r);
            while (i < end && arr[i] == arr[i + 1]) // skip duplicates
                i++;
        }
    }

    static void printCombination(int arr[], int n, int r) {
        Arrays.sort(arr);
        int data[] = new int[r];
        combinationUtil(arr, data, 0, n - 1, 0, r);
    }

    // Technique 2
    static void combinationUtil2(int arr[], int n, int r, int index, int data[], int i) {
        if (index == r) {
            for (int j = 0; j < r; j++)
                System.out.print(data[j] + " ");
            System.out.println();
            return;
        }
        if (i >= n)
            return;
        data[index] = arr[i];
        combinationUtil2(arr, n, r, index + 1, data, i + 1); // include arr[i]
        combinationUtil2(arr, n, r, index, data, i + 1); // exclude arr[i]
    }

    static void printCombination2(int arr[], int n, int r) {
        int data[] = new int[r];
        combinationUtil2(arr, n, r, 0, data, 0);
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5 };
        int r = 3;
        int n = arr.length;
        printCombination(arr, n, r);
        System.out.println("----");
        printCombination2(arr, n, r);
    }
}
