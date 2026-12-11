/* geeksforgeeks */

public class Main_24 {
    // public static void main(String[] args) {
    //     String expression = "[()]{}{[()()]()}";

    //     if (check(expression)) {
    //         System.out.println("Balanced");
    //     } else {
    //         System.out.println("Not Balanced");
    //     }
    // }

    // static boolean check(String expression) {
    //     int n = expression.length();

    //     // Base cases
    //     if (n == 0) {
    //         return true;
    //     }

    //     if (n == 1) {
    //         return false;
    //     }

    //     if (expression.charAt(0) == ')' || expression.charAt(0) == '}' || expression.charAt(0) == ']') {
    //         return false;
    //     }

    //     char close = closing(expression.charAt(0));

    //     int count = 0;
    //     int i;

    //     for (i = 1; i < n; i++) {
    //         if (expression.charAt(i) == expression.charAt(0)) {
    //             count++;
    //         }

    //         if (expression.charAt(i) == close) {
    //             if (count == 0) {
    //                 break;
    //             }

    //             count--;
    //         }
    //     }

    //     if (i == n) {
    //         return false;
    //     }

    //     return check(expression.substring(1, i)) && check(expression.substring(i + 1));
    // }

    // static char closing(char charAt) {
    //     switch (charAt) {
    //         case '(' -> {
    //             return ')';
    //         }

    //         case '{' -> {
    //             return '}';
    //         }

    //         case '[' -> {
    //             return ']';
    //         }

    //         default -> {
    //             return '0';
    //         }
    //     }
    // }
}
