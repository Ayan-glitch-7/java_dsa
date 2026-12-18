/* geeksforgeeks */

public class Main_19 {
    // public ArrayList<String> generateGrayCodes(int n) {
    //     ArrayList<String> ans = new ArrayList<>();

    //     helper(0, 1 << n, n, ans);

    //     return ans;
    // }

    // static void helper(int i, int limit, int n, ArrayList<String> ans) {
    //     // base case
    //     if (i == limit) {
    //         return;
    //     }

    //     int gray = i ^ (i >> 1);
    //     String binary = Integer.toBinaryString(gray);

    //     while (binary.length() < n) {
    //         binary = "0" + binary;
    //     }

    //     ans.add(binary);

    //     helper(i + 1, limit, n, ans);
    // }
}
