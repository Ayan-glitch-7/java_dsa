/* LEETCODE (# 394) */

public class Main_14 {
    // public String decodeString(String s) {
    //     int[] index = { 0 };

    //     return helper(s, index);
    // }

    // static String helper(String s, int[] index) {
    //     StringBuilder ans = new StringBuilder();
    //     int digit = 0;

    //     while (index[0] < s.length()) {
    //         if (Character.isDigit(s.charAt(index[0]))) {
    //             digit = digit * 10 + s.charAt(index[0]) - '0';

    //             index[0]++;
    //         }

    //         else if (s.charAt(index[0]) == '[') {
    //             index[0]++;
    //             String decoded = helper(s, index);

    //             for (int i = 0; i < digit; i++) {
    //                 ans.append(decoded);
    //             }

    //             digit = 0;
    //         }

    //         else if (s.charAt(index[0]) == ']') {
    //             index[0]++;

    //             return ans.toString();
    //         }

    //         else {
    //             ans.append(s.charAt(index[0]));
    //             index[0]++;
    //         }

    //     }

    //     return ans.toString();
    // }
}
