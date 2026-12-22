package _01lectures._13oops._07oops._01collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class _01main {
    public static void main(String[] args) {
        List<Integer> list1 = new ArrayList<>();

        List<Integer> list2 = new LinkedList<>();
        list2.add(10);
        list2.add(7);
        list2.add(17);
        list2.add(27);
        System.out.println(list2);

        List<Integer> vector = new Vector<>();
        vector.add(10);
        vector.add(7);
        vector.add(17);
        vector.add(27);
        System.out.println(vector);
    }
}
