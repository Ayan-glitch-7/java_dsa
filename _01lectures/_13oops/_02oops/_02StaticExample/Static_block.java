package _01lectures._13oops._02oops._02StaticExample;

// this is a demo to show initialization of static variables
public class Static_block {
    static int a = 4;
    static int b;

    // will once run once when the first object is created i.e. when the class is
    // loaded for the first time
    static {
        System.out.println("i am in a static block");
        b = a * 5;
    }

    public static void main(String[] args) {
        Static_block obj1 = new Static_block();
        System.out.println(Static_block.a + " " + Static_block.b);

        Static_block.b += 3;

        Static_block obj2 = new Static_block();
        System.out.println(Static_block.a + " " + Static_block.b);
    }
}
