package _01lectures._13oops._03oops._02polymorphism;

public class _02circles extends _01shapes {
    // this will run when object of _02circles is created
    // hence it is overriding the parent method
    @Override // this is called annotation
    void area() {
        System.out.println("area is (pie * radius * radius)");
    }
}
