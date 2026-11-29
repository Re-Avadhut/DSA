package STS;

//Quick Sort (Lomuto partition, last element as pivot)
//place pivot at its final position, smaller on left, greater on right, recurse
//tc: O(n log n) avg, O(n^2) worst sc: O(log n) stack  |  in-place, not stable

public class QuickSort {
    static void swap(int arr[], int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static int partition(int arr[], int low, int high) {
        int pivot = arr[high];
        int i = low - 1; // end of "<= pivot" zone
        for (int j = low; j < high; j++)
            if (arr[j] <= pivot)
                swap(arr, ++i, j);
        swap(arr, i + 1, high);
        return i + 1;
    }

    static void sort(int arr[], int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            sort(arr, low, pi - 1);
            sort(arr, pi + 1, high);
        }
    }

    public static void main(String[] args) {
        int arr[] = { 10, 7, 8, 9, 1, 5 };
        sort(arr, 0, arr.length - 1);
        System.out.println("sorted array");
        for (int x : arr)
            System.out.print(x + " ");
        System.out.println();
    }
}
