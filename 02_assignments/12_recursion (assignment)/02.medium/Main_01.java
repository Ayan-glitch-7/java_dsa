/* LEETCODE (# 39) */

public class Main_01 {
    // public List<List<Integer>> combinationSum(int[] candidates, int target) {

    //     List<List<Integer>> ans = new ArrayList<>();
    //     List<Integer> curr = new ArrayList<>();

    //     combination(candidates, target, 0, curr, ans);

    //     return ans;
    // }

    // static void combination(int[] candidates, int target, int index,
    //         List<Integer> curr, List<List<Integer>> ans) {

    //     // base case
    //     if (target == 0) {
    //         ans.add(new ArrayList<>(curr));
    //         return;
    //     }

    //     for (int i = index; i < candidates.length; i++) {

    //         if (candidates[i] <= target) {

    //             curr.add(candidates[i]);

    //             combination(candidates, target - candidates[i], i, curr, ans);

    //             // backtracking
    //             curr.remove(curr.size() - 1);
    //         }
    //     }
    // }
}
