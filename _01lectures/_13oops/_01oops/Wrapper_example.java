package _01lectures._13oops._01oops;

public class Wrapper_example {
    public static void main(String[] args) {
        // int a = 10;
        // int b = 20;

        // Integer num = 45;

        // final int bonus = 10;
        // bonus = 9;

        Integer a = 10;
        Integer b = 20;

        swap(a, b);

        System.out.println(a + " " + b);

        final A ayan = new A("Ayan");
        ayan.name = "Aditi";

        // when a non-primitive is final you cannot reassign it
        // ayan = new A("Aditi");

        A obj;

        for (int i = 0; i < 10000; i++) {
            obj = new A("random name");
        }

    }

    static void swap(Integer a, Integer b) {
        int temp = a;
        a = b;
        b = temp;
    }
}

class A {
    // final int num;
    final int num = 1;
    String name;

    A(String name) {
        System.out.println("object is created");
        this.name = name;
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("object is destroyed");
    }
}
