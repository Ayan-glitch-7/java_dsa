package _01lectures._13oops._05oops._02intefaces;

public class _07powerEngine implements _01engine {
    @Override
    public void start() {
        System.out.println("Power engine starts");
    }

    @Override
    public void stop() {
        System.out.println("Powe engine stops");
    }

    @Override
    public void acc() {
        System.out.println(" Power engine accelerates");
    }
}
