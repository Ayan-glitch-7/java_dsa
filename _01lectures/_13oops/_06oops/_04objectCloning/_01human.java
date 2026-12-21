package _01lectures._13oops._06oops._04objectCloning;

public class _01human implements Cloneable {
    int age;
    String name;
    int[] arr;

    public _01human(int age, String name) {
        this.age = age;
        this.name = name;
        this.arr = new int[] { 1, 3, 5, 7, 9 };
    }

    // public _01human(_01human other) {
    // this.age = other.age;
    // this.name = other.name;
    // }

    // @Override
    // public Object clone() throws CloneNotSupportedException {
    // return super.clone();
    // }

    @Override
    public Object clone() throws CloneNotSupportedException {
        // this is a deep copy
        _01human twin = (_01human) (super.clone()); // this actually shalow copy

        // make a deep copy
        twin.arr = new int[twin.arr.length];
        for (int i = 0; i < twin.arr.length; i++) {
            twin.arr[i] = this.arr[i];
        }

        return twin;
    }
}
