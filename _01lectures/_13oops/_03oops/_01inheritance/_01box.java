package _01lectures._13oops._03oops._01inheritance;

public class _01box {
    double l;
    double h;
    double w;

    _01box() {
        this.l = -1;
        this.h = -1;
        this.w = -1;
    }

    // cube
    _01box(double side) {
        // super(); // object class

        this.l = side;
        this.h = side;
        this.w = side;
    }

    _01box(double l, double h, double w) {
        System.out.println("box class constructor");
        this.l = l;
        this.h = h;
        this.w = w;
    }

    _01box(_01box old) {
        this.l = old.l;
        this.h = old.h;
        this.w = old.w;
    }

    public void information() {
        System.out.println("running the box");
    }

}
