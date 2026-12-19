package _01lectures._13oops._03oops._01inheritance;

public class _04boxPrice extends _03boxWeight {
    double cost;

    _04boxPrice() {
        super();

        this.cost = -1;
    }

    _04boxPrice(double cost) {
        super();

        this.cost = cost;
    }

    _04boxPrice(_04boxPrice other) {
        super();

        this.cost = other.cost;
    }

    _04boxPrice(double side, double weight, double cost) {
        super(side, weight);

        this.cost = cost;
    }
}
