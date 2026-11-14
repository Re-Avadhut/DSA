package DAALab;

import java.util.Arrays;

public class MaxRow {
    static int[][] removeMaxRow(int[][] matrix) {
        int remove = 0, best = Integer.MIN_VALUE;
        for (int i = 0; i < matrix.length; i++) {
            int sum = 0;
            for (int value : matrix[i]) sum += value;
            if (sum > best) {
                best = sum;
                remove = i;
            }
        }

        int[][] result = new int[matrix.length - 1][];
        for (int i = 0, j = 0; i < matrix.length; i++) {
            if (i != remove) result[j++] = Arrays.copyOf(matrix[i], matrix[i].length);
        }
        return result;
    }
}
