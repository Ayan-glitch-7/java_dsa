package _01lectures._07stringsAndStringBuilder;

import java.util.Arrays;

public class Methods {
    public static void main(String[] args) {
        String name = "Mohd Ayan";

        System.out.println(Arrays.toString(name.toCharArray()));
        System.out.println(name.toLowerCase());
        System.out.println(name.indexOf("a"));

        System.out.println("      Ayan      ".strip());

        System.out.println(Arrays.toString(name.split((" "))));
    }
}
