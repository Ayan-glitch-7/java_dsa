package _01lectures._10bitwiseOperators;

public class Power_of_2 {
    public static void main(String[] args) {
        int n = 31;
        boolean ans = (n & (n - 1)) == 0;
        System.out.println(ans);
    }
}
