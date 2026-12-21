package _01lectures._13oops._06oops._03exceptionHandling;

public class _01main {
    public static void main(String[] args) {
        int a = 5;
        int b = 0;

        try {
            // int c = a / b;
            // divide(a, b);

            // mimicing
            // throw new Exception("just for fun");

            String name = "ayan";
            if (name.equals("ayan")) {
                throw new _02myException("wrong name");
            }
        } catch (_02myException e) {
            System.out.println(e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("normal exception");
        } finally {
            System.out.println("this will always execute");
        }
    }

    static int divide(int a, int b) throws ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("do not divide by 0");
        }

        return a / b;
    }
}
