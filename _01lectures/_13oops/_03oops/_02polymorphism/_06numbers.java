package _01lectures._13oops._03oops._02polymorphism;

public class _06numbers {
    void sum(int a) {
        System.out.println(a);
    }

    void sum(int a, int b) {
        System.out.println(a + b);
    }

    void sum(int a, int b, int c) {
        System.out.println(a + b + c);
    }

    public static void main(String[] args) {
        _06numbers number = new _06numbers();

        number.sum(3);
        number.sum(3, 5);
        number.sum(3, 5, 7);
    }
}
