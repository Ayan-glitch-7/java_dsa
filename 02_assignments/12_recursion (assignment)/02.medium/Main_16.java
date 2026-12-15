/* LEETCODE (# 241) */

public class Main_16 {
    // public List<Integer> diffWaysToCompute(String expression) {
    //     return helper(expression);
    // }

    // public List<Integer> helper(String expression) {
    //     List<Integer> ans = new ArrayList<>();

    //     // base case
    //     if (expression.length() == 0) {
    //         return ans;
    //     }

    //     if (expression.matches("\\d+")) {
    //         ans.add(Integer.parseInt(expression));
    //         return ans;
    //     }

    //     for (int i = 0; i < expression.length(); i++) {
    //         if (expression.charAt(i) == '+' || expression.charAt(i) == '-' || expression.charAt(i) == '*') {

    //             char op = expression.charAt(i);

    //             List<Integer> left = helper(expression.substring(0, i));
    //             List<Integer> right = helper(expression.substring(i + 1));

    //             for (int x = 0; x < left.size(); x++) {
    //                 for (int y = 0; y < right.size(); y++) {

    //                     if (op == '+') {
    //                         ans.add(left.get(x) + right.get(y));
    //                     }

    //                     if (op == '-') {
    //                         ans.add(left.get(x) - right.get(y));
    //                     }

    //                     if (op == '*') {
    //                         ans.add(left.get(x) * right.get(y));
    //                     }
    //                 }
    //             }
    //         }
    //     }

    //     return ans;
    // }
}
