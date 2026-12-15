/* LEETCODE (# 1486) */

public class Main_18 {
    // public boolean predictTheWinner(int[] nums) {
    //     int result = helper(nums, 0, nums.length - 1);

    //     if (result >= 0) {
    //         return true;
    //     }

    //     return false;
    // }

    // static int helper(int[] nums, int start, int end) {
    //     // base case
    //     if (start == end) {
    //         return nums[start];
    //     }

    //     int left = nums[start] - helper(nums, start + 1, end);
    //     int right = nums[end] - helper(nums, start, end - 1);

    //     int ans = Math.max(left, right);

    //     return ans;
    // }
}
