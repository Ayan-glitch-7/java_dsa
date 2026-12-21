package _01lectures._13oops._06oops._02comparing;

import java.util.Arrays;

public class _02main {
    public static void main(String[] args) {
        _01student ayan = new _01student(10, 91.4f);
        _01student shivam = new _01student(7, 81.4f);
        _01student kush = new _01student(9, 89.4f);
        _01student tanmay = new _01student(5, 85.4f);
        _01student somu = new _01student(3, 80.4f);

        _01student[] list = { ayan, shivam, kush, tanmay, somu };
        System.out.println(Arrays.toString(list));

        Arrays.sort(list);
        System.out.println(Arrays.toString(list));

        // if (ayan.compareTo(shivam) > 0) {
        // System.out.println(ayan.compareTo(shivam));
        // System.out.println("ayan has more marks than shivam");
        // }
    }
}
