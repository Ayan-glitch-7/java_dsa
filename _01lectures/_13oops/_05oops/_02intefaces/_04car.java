package _01lectures._13oops._05oops._02intefaces;

public class _04car implements _01engine, _02brake, _03media {
    @Override
    public void start() {
        System.out.println("i start like a normal car");
    }

    @Override
    public void stop() {
        System.out.println("i stop like a normal car");
    }

    @Override
    public void acc() {
        System.out.println("i accelerate like a normal car");
    }

    @Override
    public void brake() {
        System.out.println("i brake like a normal car");
    }
}
