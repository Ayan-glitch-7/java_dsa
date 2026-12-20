package _01lectures._13oops._05oops._02intefaces;

public class _08electricEngine implements _01engine {
    @Override
    public void start() {
        System.out.println("Electric engine starts");
    }

    @Override
    public void stop() {
        System.out.println("Electric engine stops");
    }

    @Override
    public void acc() {
        System.out.println(" Electric engine accelerates");
    }
}
