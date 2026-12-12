/* LEETCODE (# 779) */

public class Main_05 {
    // public int kthGrammar(int n, int k) {
    //     return helper(n, k);
    // }

    // static int helper(int n, int k) {
    //     // base case
    //     if (n == 1) {
    //         return 0;
    //     }

    //     int mid = (int) Math.pow(2, n - 2);

    //     if (k <= mid) {
    //         return helper(n - 1, k);
    //     }

    //     if (k > mid) {
    //         int newK = k - mid;

    //         int ans = helper(n - 1, newK);

    //         if (ans == 1) {
    //             return 0;
    //         } else {
    //             return 1;
    //         }
    //     }

    //     return 0;
    // }
}
