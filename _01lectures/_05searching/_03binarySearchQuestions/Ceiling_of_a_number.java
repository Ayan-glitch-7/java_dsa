package _01lectures._05searching._03binarySearchQuestions;

public class Ceiling_of_a_number {
    public static void main(String[] args) {

        int[] arr = { 2, 3, 5, 9, 14, 16, 18 };
        int target = 15;

        int ans = search(arr, target);
        System.out.println(ans);
    }

    static int search(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = (start + (end - start) / 2);

            if (arr[mid] > target) {
                end = mid - 1;
            } else if (arr[mid] < target) {
                start = mid + 1;
            } else {
                return arr[mid];
            }
        }
        return arr[start];
    }
}