package _01lectures._13oops._03oops._01inheritance;

public class _02main {
    public static void main(String[] args) {
        _01box box1 = new _01box();
        System.out.println(box1.l + " " + box1.h + " " + box1.w);

        _01box box2 = new _01box(3);
        System.out.println(box2.l + " " + box2.h + " " + box2.w);

        _01box box3 = new _01box(2, 5, 7);
        System.out.println(box3.l + " " + box3.h + " " + box3.w);

        _01box box4 = new _01box(box3);
        System.out.println(box4.l + " " + box4.h + " " + box4.w);

        _03boxWeight box5 = new _03boxWeight();
        System.out.println(box5.l + " " + box5.h + " " + box5.w + " " + box5.weight);

        _01box box6 = new _03boxWeight(2, 3, 4, 9);
        System.out.println(box6.w);

        // there are many variables in both parent and child classes
        // you are given access to variables that are in the reference type
        // hence you should have access to weight variable
        // this also means, that the ones you are trying to access should be initialized
        // but here, when the object itself is of type parent class, how will you call the constructor of child class
        // this is why error

        // _03boxWeight box7 = new _01box(2, 3, 4);
        // System.out.println(box7.l);

        _04boxPrice box8 = new _04boxPrice(5, 8, 200);
    }
}
