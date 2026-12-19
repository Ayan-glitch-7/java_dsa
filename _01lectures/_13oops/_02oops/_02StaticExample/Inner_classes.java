package _01lectures._13oops._02oops._02staticExample;

// outside classes cannot be static
public class Inner_classes {
    // inner classes can be static
    static class Test {
        String name;

        public Test(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    public static void main(String[] args) {
        Test a = new Test("Ayan");
        Test b = new Test("Aditi");

        System.out.println(a.name);
        System.out.println(b.name);
    }
}

// static class A {
// }
