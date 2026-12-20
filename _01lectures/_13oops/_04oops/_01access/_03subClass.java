package _01lectures._13oops._04oops._01access;

public class _03subClass extends _01a {

    public _03subClass(int num, String name) {
        super(num, name);
    }

    public static void main(String[] args) {
        _03subClass obj = new _03subClass(45, "Ayan");

        int[] a = obj.arr;
    }
}
