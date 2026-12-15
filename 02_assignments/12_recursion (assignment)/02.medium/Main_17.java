/* LEETCODE (# 17) */

public class Main_17 {
    // public List<String> letterCombinations(String digits) {
    //     String[] mapping = {
    //             "", "", "abc", "def", "ghi",
    //             "jkl", "mno", "pqrs", "tuv", "wxyz"
    //     };

    //     if (digits.length() == 0) {
    //         return new ArrayList<>();
    //     }

    //     return helper("", digits, mapping);
    // }

    // static List<String> helper(String p, String up, String[] mapping) {
    //     // base case
    //     if (up.length() == 0) {
    //         List<String> ans = new ArrayList<>();
    //         ans.add(p);

    //         return ans;
    //     }

    //     int digit = up.charAt(0) - '0';

    //     String letters = mapping[digit];

    //     List<String> list = new ArrayList<>();

    //     for (int i = 0; i < letters.length(); i++) {
    //         char ch = letters.charAt(i);

    //         list.addAll(helper(p + ch, up.substring(1), mapping));
    //     }

    //     return list;
    // }
}
