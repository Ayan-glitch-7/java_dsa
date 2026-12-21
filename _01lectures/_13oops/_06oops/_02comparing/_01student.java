package _01lectures._13oops._06oops._02comparing;

public class _01student implements Comparable<_01student> {
    int rollNo;
    float marks;

    public _01student(int rollNo, float marks) {
        this.rollNo = rollNo;
        this.marks = marks;
    }

    @Override
    public int compareTo(_01student o) {
        int diff = (int) (this.marks - o.marks);

        // if diff == 0 : means both are equal
        // if diff < 0 : means o is bigger
        // if diff > 0 : means o is small
        return diff;
    }

    @Override
    public String toString() {
        return marks + "";
    }
}
