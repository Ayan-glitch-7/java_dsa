package _01lectures._13oops._05oops._01abstractDemo;

public class _04daughter extends _01parent {
    public _04daughter(int age) {
        super(age);
    }

    @Override
    void career() {
        System.out.println("i am going to be a doctor");
    }

    @Override
    void partner() {
        System.out.println("i love ayan, he is 22");
    }
}
