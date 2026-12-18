package _01lectures._12recursion._02recursion;

public class One_to_n {
    public static void main(String[] args) {
        print(5);
    }

    static void print(int n) {
        if (n == 0) {
            return;
        }
        
        print(n - 1);
        System.out.println(n);
    }
}
 