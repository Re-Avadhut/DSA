package DAALab;

public class CountSmaller {
    static int[] count(int[] values) {
        int n = values.length;
        int[] order = new int[n], counts = new int[n], temp = new int[n];
        for (int i = 0; i < n; i++) order[i] = i;
        sort(values, order, counts, temp, 0, n - 1);
        return counts;
    }

    private static void sort(int[] a, int[] order, int[] count, int[] temp, int left, int right) {
        if (left >= right) return;
        int middle = (left + right) / 2;
        sort(a, order, count, temp, left, middle);
        sort(a, order, count, temp, middle + 1, right);

        int i = left, j = middle + 1, smaller = 0, k = left;
        while (i <= middle && j <= right) {
            if (a[order[j]] < a[order[i]]) {
                temp[k++] = order[j++];
                smaller++;
            } else {
                count[order[i]] += smaller;
                temp[k++] = order[i++];
            }
        }
        while (i <= middle) {
            count[order[i]] += smaller;
            temp[k++] = order[i++];
        }
        while (j <= right) temp[k++] = order[j++];
        for (i = left; i <= right; i++) order[i] = temp[i];
    }
}
