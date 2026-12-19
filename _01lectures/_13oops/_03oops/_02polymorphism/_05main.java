package _01lectures._13oops._03oops._02polymorphism;

public class _05main {
    public static void main(String[] args) {
        _01shapes shape = new _01shapes();
        _01shapes circle = new _02circles();
        _01shapes square = new _03squares();
        _01shapes triangle = new _04triangles();

        shape.area();
        circle.area();
        square.area();
        triangle.area();
    }
}
