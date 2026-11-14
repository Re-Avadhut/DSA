package DAALab;

public class FloorSearch {
    static int floorIndex(int[] sorted, int target) {
        return floorIndex(sorted, target, 0, sorted.length - 1, -1);
    }

    private static int floorIndex(int[] a, int target, int low, int high, int answer) {
        if (low > high) return answer;
        int middle = (low + high) / 2;
        if (a[middle] <= target)
            return floorIndex(a, target, middle + 1, high, middle);
        return floorIndex(a, target, low, middle - 1, answer);
    }
}
