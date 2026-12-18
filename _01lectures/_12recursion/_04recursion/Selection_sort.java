package _01lectures._12recursion._04recursion;

import java.util.Arrays;

public class Selection_sort {
    public static void main(String[] args) {
        int arr[] = { 64, 34, 25, 12, 22, 11, 90 };

        selectionSort(arr, arr.length, 0);

        System.out.println("Sorted array : ");
        System.out.println(Arrays.toString(arr));
    }

    static void selectionSort(int[] arr, int n, int max) {
        // base case
        if (n == 1) {
            return;
        }

        for (int i = 0; i < n; i++) {
            if (arr[i] > arr[max]) {
                max = i;
            }
        }

        int temp = arr[n - 1];
        arr[n - 1] = arr[max];
        arr[max] = temp;

        selectionSort(arr, n - 1, 0);

    }
}