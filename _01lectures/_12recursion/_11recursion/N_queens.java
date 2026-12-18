package _01lectures._12recursion._11recursion;

public class N_queens {
    public static void main(String[] args) {
        int n = 4;
        boolean[][] board = new boolean[n][n];

        System.out.println(nQueens(board, 0));
    }

    static int nQueens(boolean[][] board, int r) {
        // base case
        if (r == board.length) {
            display(board);
            System.out.println();

            return 1;
        }

        int count = 0;

        // Try every column in the current row
        for (int c = 0; c < board.length; c++) {

            // Place the queen if the position is safe
            if (isSafe(board, r, c)) {
                board[r][c] = true;

                count = count + nQueens(board, r + 1);

                // Backtracking
                board[r][c] = false;
            }
        }

        return count;
    }

    static void display(boolean[][] board) {
        for (boolean[] r : board) {
            for (boolean element : r) {
                if (element == true) {
                    System.out.print(" Q ");
                } else {
                    System.out.print(" X ");
                }
            }

            System.out.println();
        }
    }

    static boolean isSafe(boolean[][] board, int r, int c) {

        // Check vertical
        for (int i = 0; i < r; i++) {
            if (board[i][c] == true) {
                return false;
            }
        }

        // Check horizontal
        for (int i = 0; i < c; i++) {
            if (board[r][i] == true) {
                return false;
            }
        }

        // Check left diagonal
        int maxLeft = Math.min(r, c);

        for (int i = 1; i <= maxLeft; i++) {
            if (board[r - i][c - i] == true) {
                return false;
            }
        }

        // Check right diagonal
        int maxRight = Math.min(r, board.length - c - 1);

        for (int i = 1; i <= maxRight; i++) {
            if (board[r - i][c + i] == true) {
                return false;
            }
        }

        return true;
    }
}