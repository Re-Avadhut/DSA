package DAALab;

import java.util.Scanner;

public class RecursiveFloorBinarySearch {
    private static int findFloorIndex(int[] values, int target, int low, int high, int bestIndex) {
        if (low > high) {
            return bestIndex;
        }

        int middle = low + (high - low) / 2;
        if (values[middle] <= target) {
            return findFloorIndex(values, target, middle + 1, high, middle);
        }
        return findFloorIndex(values, target, low, middle - 1, bestIndex);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) {
            values[i] = scanner.nextInt();
        }

        int target = scanner.nextInt();
        int floorIndex = findFloorIndex(values, target, 0, n - 1, -1);

        if (floorIndex == -1) {
            System.out.println(
                    "No closest item with an ID less than or equal to "
                            + target
                            + " exists in the warehouse");
        } else {
            System.out.println(
                    "The closest item ID less than or equal to "
                            + target
                            + " is "
                            + values[floorIndex]);
        }

        scanner.close();
    }
}
