package _01lectures._02statements._01conditionalsAndLoops;

import java.util.Scanner;

public class Alphabet_case_check {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        char ch = in.next().trim().charAt(0);
        System.out.println(ch);

        if (ch >= 'a' && ch <= 'z') {
            System.out.println("LOWERCASE");
        } else {
            System.out.println("UPPERCASE");
        }

        in.close();
    }
}
