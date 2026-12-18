package _01lectures._03functionsOrMethods;

public class String_example {
    public static void main(String[] args) {
        String message = greet();
        System.out.println(message);
    }

    static String greet() {
        String greeting = "how are you?";
        return greeting;
    }
}
