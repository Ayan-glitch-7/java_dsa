/* LEETCODE (# 79) */

public class Main_02 {
    // public boolean exist(char[][] board, String word) {
    //     boolean ans = false;

    //     for (int i = 0; i < board.length; i++) {
    //         for (int j = 0; j < board[0].length; j++) {

    //             ans = helper(board, word, i, j, 0);

    //             if (ans) {
    //                 return true;
    //             }
    //         }
    //     }

    //     return ans;
    // }

    // static boolean helper(char[][] board, String word, int r, int c, int i) {
    //     // base case
    //     if (i == word.length()) {
    //         return true;
    //     }

    //     // boundary check
    //     if (r < 0 || c < 0 || r >= board.length || c >= board[0].length) {
    //         return false;
    //     }

    //     if (board[r][c] == word.charAt(i)) {
    //         board[r][c] = '#';

    //         boolean found = helper(board, word, r + 1, c, i + 1) || helper(board, word, r, c + 1, i + 1)
    //                 || helper(board, word, r - 1, c, i + 1) || helper(board, word, r, c - 1, i + 1);

    //         // backtracking
    //         board[r][c] = word.charAt(i);

    //         return found;
    //     }

    //     return false;
    // }
}
