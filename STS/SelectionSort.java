package STS;

//Selection Sort
//repeatedly pick the minimum of the unsorted part and swap it to the front
//tc: O(n^2) sc: O(1)  |  in-place, not stable

public class SelectionSort {
    static void sort(int arr[]) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++)
                if (arr[j] < arr[minIdx])
                    minIdx = j;
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }

    static void printArray(int arr[]) {
        for (int x : arr)
            System.out.print(x + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        int arr[] = { 64, 25, 12, 22, 11 };
        sort(arr);
        System.out.println("Sorted array");
        printArray(arr);
    }
}
