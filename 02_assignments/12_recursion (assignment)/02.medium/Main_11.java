/* hackerrank */

public class Main_11 {

    /* THE POWER SUM */

    // public static int powerSum(int X, int N) {
    //     return helper(X, N, 1);
    // }

    // static int helper(int target, int power, int curr) {

    //     // base case
    //     if (target == 0) {
    //         return 1;
    //     }

    //     int count = 0;
    //     int i = curr;

    //     while (true) {
    //         int currPow = (int) Math.pow(i, power);

    //         if (currPow > target) {
    //             break;
    //         }

    //         count = count + helper(target - currPow, power, i + 1);

    //         i++;
    //     }

    //     return count;
    // }

    

    /* CROSSWORD PUZZLE */



    /* RECURSIVE DIGIT SUM */

    // public static int superDigit(String n, int k) {
    //     String p = "";

    //     for (int i = 0; i < k; i++) {
    //         p = p + n;
    //     }

    //     return helper(p);
    // }

    // static int helper(String p) {
    //     // base case
    //     if (p.length() == 1) {
    //         return Integer.parseInt(p);
    //     }

    //     int sum = 0;

    //     for (int i = 0; i < p.length(); i++) {
    //         sum = sum + p.charAt(i) - '0';
    //     }

    //     return helper(String.valueOf(sum));
    // }



    /* SIMPLIFIED CHESS ENGINE */



    /* PASSWORD CRACKER */



    /* STONE DIVISION, REVISITED */
}
