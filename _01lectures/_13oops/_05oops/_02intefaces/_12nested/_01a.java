package _01lectures._13oops._05oops._02intefaces._12nested;

public class _01a {
    // nested interfaces
    public interface nestedInterface {
        boolean isOdd(int num);
    }
}

class _02b implements _01a.nestedInterface {
    @Override
    public boolean isOdd(int num) {
        return (num & 1) == 1;
    }
}
