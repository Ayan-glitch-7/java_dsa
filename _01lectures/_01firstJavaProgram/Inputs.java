package _01lectures._01firstJavaProgram;

import java.util.Scanner;

public class Inputs {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        // System.out.print("please enter some no: ");
        // int roll_no = in.nextInt();
        // System.out.println("Your roll no is " + roll_no);

        // int a = 345_000_000;
        // System.out.println(a);

        // String name = in.nextLine();
        // System.out.println(name);

        float marks = in.nextFloat();
        System.out.println(marks);

        in.close();
    }
}
