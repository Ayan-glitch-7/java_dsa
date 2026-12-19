package _01lectures._13oops._03oops._01inheritance;

public class _03boxWeight extends _01box {
    double weight;

    _03boxWeight() {
        this.weight = -1;
    }

    _03boxWeight(double l, double h, double w, double weight) {
        System.out.println("boxWeight class constructor");
        super(l, h, w); // call the parent class constructor
        // used to initialize values present in parent class constructor

        this.weight = weight;
    }

    _03boxWeight(_03boxWeight other) {
        super(other);

        this.weight = other.weight;
    }

    _03boxWeight(double side, double weight) {
        super(side);

        this.weight = weight;
    }
}
