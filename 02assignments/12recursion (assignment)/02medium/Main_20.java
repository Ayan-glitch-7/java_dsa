/* LEETCODE (# 40) */

public class Main_20 {
    // public List<List<Integer>> combinationSum2(int[] candidates, int target) {
    //     List<List<Integer>> ans = new ArrayList<>();
    //     List<Integer> curr = new ArrayList<>();

    //     Arrays.sort(candidates);

    //     helper(candidates, target, 0, curr, ans);

    //     return ans;
    // }

    // static void helper(int[] candidates, int target, int index,
    //         List<Integer> curr, List<List<Integer>> ans) {

    //     // base case
    //     if (target == 0) {
    //         ans.add(new ArrayList<>(curr));
    //         return;
    //     }

    //     for (int i = index; i < candidates.length; i++) {
    //         if (i > index && candidates[i] == candidates[i - 1]) {
    //             continue;
    //         }

    //         if (candidates[i] <= target) {
    //             curr.add(candidates[i]);

    //             helper(candidates, target - candidates[i], i + 1, curr, ans);

    //             // backtracking
    //             curr.remove(curr.size() - 1);
    //         }
    //     }
    // }
}
