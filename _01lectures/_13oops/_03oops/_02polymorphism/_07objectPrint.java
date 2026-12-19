package _01lectures._13oops._03oops._02polymorphism;

public class _07objectPrint {
    int num;

    _07objectPrint(int num) {
        this.num = num;
    }

    @Override
    public String toString() {
        return "ObjectPrint{" + "num=" + num + "}";
    }

    public static void main(String[] args) {
        _07objectPrint obj = new _07objectPrint(55);

        System.out.println(obj);
    }
}
