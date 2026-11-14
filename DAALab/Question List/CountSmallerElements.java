package DAALab;

import java.util.Scanner;

public class CountSmallerElements {
    private static void mergeSort(
            int[] values,
            int[] order,
            int[] counts,
            int[] temporaryOrder,
            int left,
            int right) {
        if (left >= right) {
            return;
        }

        int middle = left + (right - left) / 2;
        mergeSort(values, order, counts, temporaryOrder, left, middle);
        mergeSort(values, order, counts, temporaryOrder, middle + 1, right);

        int i = left;
        int j = middle + 1;
        int smallerOnRight = 0;
        int position = left;

        while (i <= middle && j <= right) {
            if (values[order[j]] < values[order[i]]) {
                temporaryOrder[position++] = order[j++];
                smallerOnRight++;
            } else {
                counts[order[i]] += smallerOnRight;
                temporaryOrder[position++] = order[i++];
            }
        }

        while (i <= middle) {
            counts[order[i]] += smallerOnRight;
            temporaryOrder[position++] = order[i++];
        }

        while (j <= right) {
            temporaryOrder[position++] = order[j++];
        }

        for (i = left; i <= right; i++) {
            order[i] = temporaryOrder[i];
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] values = new int[n];
        int[] order = new int[n];
        int[] counts = new int[n];
        int[] temporaryOrder = new int[n];

        for (int i = 0; i < n; i++) {
            values[i] = scanner.nextInt();
            order[i] = i;
        }

        if (n > 0) {
            mergeSort(values, order, counts, temporaryOrder, 0, n - 1);
        }

        for (int i = 0; i < n; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(counts[i]);
        }
        System.out.println();

        scanner.close();
    }
}
