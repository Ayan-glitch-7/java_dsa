package _01lectures._13oops._05oops._01abstractDemo;

public abstract class _01parent {
    int age;
    final int value;

    public _01parent(int age) {
        this.age = age;
        value = 12345;
    }

    // you cannot create abstract constructors
    // abstarct _01parent(int age) {
    // }

    // we can create static methods in abstract classes
    static void hello() {
        System.out.println("hey!");
    }

    void normal() {
        System.out.println("normal method");
    }

    abstract void career();

    abstract void partner();
}
