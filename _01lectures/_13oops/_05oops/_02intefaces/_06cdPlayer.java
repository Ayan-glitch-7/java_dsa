package _01lectures._13oops._05oops._02intefaces;

public class _06cdPlayer implements _03media {
    @Override
    public void start() {
        System.out.println("music starts");
    }

    @Override
    public void stop() {
        System.out.println("music stops");
    }
}
