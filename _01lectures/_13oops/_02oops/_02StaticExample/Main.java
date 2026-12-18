package _01lectures._13oops._02oops._02StaticExample;

public class Main {
    public static void main(String[] args) {
        Human ayan = new Human(21, "Ayan", 100000, false);

        Human shivam = new Human(23, "Shivam", 90000, false);

        System.out.println(ayan.name);
        System.out.println(shivam.name);

        System.out.println(Human.population);
        System.out.println(Human.population);

        Main funn = new Main();
        funn.fun2();
    }

    // we know that something which is not static, belongs to an object
    void greet() {
        System.out.println("hello");
        // fun();
    }

    // this is not dependent on objects
    static void fun() {
        // greet();
        // you can't use this because it requires an instance
        // but the function you are using it in does not depend on instance

        // you can't access non-static stuff without referencing their instances in a
        // static context
        // hence here i am referencing it
        Main obj = new Main();
        obj.greet();
    }

    void fun2() {
        greet();
    }
}