package _01lectures._13oops._05oops._02intefaces._11extendDemo2;

public interface _01a {
    default void fun() {
        System.out.println("i am in a");
    }

    // static interface methods should always have a body
    // called via interface name
    static void greeting() {
        System.out.println("hey!");
    }
}
