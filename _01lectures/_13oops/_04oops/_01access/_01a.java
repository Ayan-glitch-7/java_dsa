package _01lectures._13oops._04oops._01access;

public class _01a {
    private int num;
    public String name;
    protected int[] arr;

    public _01a(int num, String name) {
        this.num = num;
        this.name = name;
        this.arr = new int[num];
    }

    // getter
    public int getNum() {
        return  num;
    }

    // setter
    public void setNum(int num) {
        this.num = num;
    }
}
