package _01lectures._14linkedList._01linkedList;

public class _02main {
    public static void main(String[] args) {
        _01linkedList list = new _01linkedList();

        list.insertFirst(3);
        list.insertFirst(2);

        list.insertLast(7);
        list.insertLast(10);

        list.insert(99, 2);
        list.insert(101, 1);

        list.display();

        System.out.println(list.deleteFirst());
        list.display();

        System.out.println(list.deleteLast());
        list.display();

        System.out.println(list.delete(2));
        list.display();
    }
}
