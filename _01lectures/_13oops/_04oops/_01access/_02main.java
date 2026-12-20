package _01lectures._13oops._04oops._01access;

public class _02main {
    public static void main(String[] args) {
        _01a obj = new _01a(10, "Ayan");

        // need to do a few things
        // 1. access data members
        // 2. modify data members

        // ArrayList<Integer> list = new ArrayList<>();
        // list.DEFAULT_CAPACITY;

        // obj.num;
        obj.getNum();

        String a = obj.name;

        int[] b = obj.arr;
    }
}
