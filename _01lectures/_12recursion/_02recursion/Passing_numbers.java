package _01lectures._12recursion._02recursion;

public class Passing_numbers {
    public static void main(String[] args) {
        fun(5);
    }

    static void fun(int n) {
        if (n == 0) {
            return;
        }

        System.out.println(n);
        // fun(n--);
        fun(--n);

        // n-- vs --n
    }
}
