package _01lectures._12recursion._06recursion;

import java.util.Arrays;

public class Quick_sort {
    public static void main(String[] args) {
        int[] arr = { 5, 4, 3, 1, 2 };

        quickSort(arr, 0, arr.length - 1);

        System.out.println(Arrays.toString(arr));
    }

    static void quickSort(int[] arr, int low, int high) {
        // base case
        if (low >= high) {
            return;
        }

        int start = low;
        int end = high;

        int mid = start + (end - start) / 2;
        int pivot = arr[mid];

        while (start <= end) {

            // find element greater than or equal to pivot
            while (arr[start] < pivot) {
                start++;
            }

            // find element smaller than or equal to pivot
            while (arr[end] > pivot) {
                end--;
            }

            if (start <= end) {
                int temp = arr[start];
                arr[start] = arr[end];
                arr[end] = temp;

                start++;
                end--;
            }
        }

        // sort the two partitions
        quickSort(arr, low, end);
        quickSort(arr, start, high);
    }
}
