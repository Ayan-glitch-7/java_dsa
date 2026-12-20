package _01lectures._13oops._04oops._02objects;

public class _01objectDemo {
    int num;
    float gpa;

    public _01objectDemo(int num, float gpa) {
        this.num = num;
        this.gpa = gpa;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return this.num == ((_01objectDemo) obj).num;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    protected void finalize() throws Throwable {
        super.finalize();
    }

    public static void main(String[] args) {
        // _04objectDemo obj1 = new _04objectDemo(7);
        // _04objectDemo obj2 = new _04objectDemo(7);

        // System.out.println(obj1.hashCode());
        // System.out.println(obj2.hashCode());

        // _04objectDemo obj3 = new _04objectDemo(7, 8.9f);
        // _04objectDemo obj4 = new _04objectDemo(7, 6.9f);

        // if (obj3 == obj4) {
        // System.out.println("obj3 is equal to obj4");
        // }
        // if (obj3.equals(obj4)) {
        // System.out.println("obj3 is equal to obj4");
        // }

        _01objectDemo obj5 = new _01objectDemo(7, 8.9f);

        System.out.println(obj5.getClass());
    }
}
