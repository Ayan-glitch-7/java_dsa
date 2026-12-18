package _01lectures._12recursion._05recursion;

import java.util.Arrays;

public class Inplace_merge_sort {
    public static void main(String[] args) {
        int[] arr = { 5, 4, 2, 1, 3 };

        inplaceMergeSort(arr, 0, arr.length - 1);

        System.out.println(Arrays.toString(arr));
    }

    static void inplaceMergeSort(int[] arr, int start, int end) {
        // base case
        if (start >= end) {
            return;
        }

        int mid = start + (end - start) / 2;

        inplaceMergeSort(arr, start, mid);
        inplaceMergeSort(arr, mid + 1, end);

        inplaceMerge(arr, start, mid, end);
    }

    static void inplaceMerge(int[] arr, int start, int mid, int end) {
        int[] mix = new int[end - start + 1];

        int i = start;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= end) {
            if (arr[i] < arr[j]) {
                mix[k] = arr[i];
                i++;
            } else {
                mix[k] = arr[j];
                j++;
            }

            k++;
        }

        while (i <= mid) {
            mix[k] = arr[i];
            i++;
            k++;
        }

        while (j <= end) {
            mix[k] = arr[j];
            j++;
            k++;
        }

        for (int l = 0; l < mix.length; l++) {
            arr[start + l] = mix[l];
        }
    }
}
