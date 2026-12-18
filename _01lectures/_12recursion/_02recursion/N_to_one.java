package _01lectures._12recursion._02recursion;

public class N_to_one {
    public static void main(String[] args) {
        print(5);
    }

    static void print(int n) {
        if (n == 0) {
            return;
        }
        
        System.out.println(n);
        print(n - 1);
    }
}
