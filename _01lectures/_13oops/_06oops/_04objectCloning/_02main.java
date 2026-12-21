package _01lectures._13oops._06oops._04objectCloning;

import java.util.Arrays;

public class _02main {
    public static void main(String[] args) throws CloneNotSupportedException {
        _01human ayan = new _01human(21, "Mohd Ayan");
        // _01human twin = new _01human(ayan);

        _01human twin = (_01human) (ayan.clone());
        System.out.println(twin.age + " " + twin.name);
        System.out.println(Arrays.toString(twin.arr));

        twin.arr[0] = 100;

        System.out.println(Arrays.toString(twin.arr));
        System.out.println(Arrays.toString(ayan.arr));
    }
}
