package _01lectures._12recursion._02recursion;

public class Palindrome {
    public static void main(String[] args) {
        System.out.println(palin(123321));
    }

    static int reverse2(int n) {
        // sometimes you might need some additional variables in the argument
        // in that case, make another helper function

        int digits = (int) (Math.log10(n)) + 1;
        return helper(n, digits);
    }

    private static int helper(int n, int digits) {
        if (n % 10 == n) {
            return n;
        }

        int rem = n % 10;
        n = n / 10;

        return rem * (int) (Math.pow(10, digits - 1)) + helper(n, digits - 1);
    }

    static boolean palin(int n) {
        if (n == reverse2(n)) {
            return true;
        }
        return false;
    }
}
