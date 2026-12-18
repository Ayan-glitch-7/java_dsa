package _01lectures._12recursion._11recursion;

public class N_knights {
    public static void main(String[] args) {
        int n = 4;
        boolean[][] board = new boolean[n][n];

        nKnights(board, 0, 0, n);
    }

    static void nKnights(boolean[][] board, int r, int c, int knights) {

        // All knights have been placed
        if (knights == 0) {
            display(board);
            System.out.println();
            return;
        }

        // All rows have been checked
        if (r == board.length) {
            return;
        }

        // Move to next row
        if (c == board.length) {
            nKnights(board, r + 1, 0, knights);
            return;
        }

        // Place the knight if safe
        if (isSafe(board, r, c)) {
            board[r][c] = true;

            nKnights(board, r, c + 1, knights - 1);

            // Backtracking
            board[r][c] = false;
        }

        // Skip the current cell
        nKnights(board, r, c + 1, knights);
    }

    static void display(boolean[][] board) {
        for (boolean[] r : board) {
            for (boolean element : r) {
                if (element) {
                    System.out.print(" K ");
                } else {
                    System.out.print(" X ");
                }
            }

            System.out.println();
        }
    }

    static boolean isSafe(boolean[][] board, int r, int c) {

        if (isValid(board, r - 1, c - 2)) {
            if (board[r - 1][c - 2]) {
                return false;
            }
        }

        if (isValid(board, r - 1, c + 2)) {
            if (board[r - 1][c + 2]) {
                return false;
            }
        }

        if (isValid(board, r - 2, c - 1)) {
            if (board[r - 2][c - 1]) {
                return false;
            }
        }

        if (isValid(board, r - 2, c + 1)) {
            if (board[r - 2][c + 1]) {
                return false;
            }
        }

        return true;
    }

    static boolean isValid(boolean[][] board, int r, int c) {
        if (r >= 0 && r < board.length && c >= 0 && c < board.length) {
            return true;
        }

        return false;
    }
}
