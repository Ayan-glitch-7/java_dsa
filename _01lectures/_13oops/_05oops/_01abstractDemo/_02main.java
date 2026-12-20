package _01lectures._13oops._05oops._01abstractDemo;

public class _02main {
    public static void main(String[] args) {
        _03son son = new _03son(22);
        son.career();

        _04daughter daughter = new _04daughter(21);
        daughter.career();

        _01parent.hello();

        son.normal();
    }

    // you cannot directly create objects of abstract classes
    // _01parent mom = new _01parent();

    _01parent mom = new _01parent(55) {
        @Override
        void career() {
        }

        @Override
        void partner() {
        }
    };
}
