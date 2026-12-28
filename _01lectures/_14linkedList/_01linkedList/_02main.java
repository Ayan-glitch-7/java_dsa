package _01lectures._14linkedList._01linkedList;

public class _02main {
    public static void main(String[] args) {
        _01singlyLinkedList list1 = new _01singlyLinkedList();

        list1.insertFirst(3);
        list1.insertFirst(2);
        list1.display();

        list1.insertLast(7);
        list1.insertLast(10);
        list1.display();

        list1.insert(99, 2);
        list1.insert(101, 1);
        list1.display();

        // System.out.println(list1.deleteFirst());
        // list1.display();

        // System.out.println(list1.deleteLast());
        // list1.display();

        // System.out.println(list1.delete(2));
        // list1.display();

        // _03doublyLinkedList list2 = new _03doublyLinkedList();

        // list2.insertFirst(4);
        // list2.insertFirst(7);
        // list2.display();

        // list2.insertLast(10);
        // list2.insertLast(11);
        // list2.display();

        // list2.insert(24, 10);
        // list2.insert(22, 7);
        // list2.display();

        // _04circularLinkedList list3 = new _04circularLinkedList();

        // list3.insert(45);
        // list3.insert(54);
        // list3.display();

        // list3.delete(54);
        // list3.display();

        list1.insertRec(88, 2);
        list1.display();
    }
}
