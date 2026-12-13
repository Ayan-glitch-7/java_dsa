/* geeksforgeeks */

public class Main_07 {
    // public static ArrayList<Integer> increasingNumbers(int n) {
    //     ArrayList<Integer> ans = new ArrayList<>();

    //     if (n == 1) {
    //         helper(n, -1, "", ans);
    //     } else {
    //         helper(n, 0, "", ans);
    //     }

    //     return ans;
    // }

    // static void helper(int n, int prev, String curr, ArrayList<Integer> ans) {
    //     // base case
    //     if (curr.length() == n) {
    //         ans.add(Integer.parseInt(curr));

    //         return;
    //     }

    //     for (int i = prev + 1; i <= 9; i++) {
    //         curr = curr + i;

    //         helper(n, i, curr, ans);

    //         curr = curr.substring(0, curr.length() - 1);
    //     }
    // }
}
