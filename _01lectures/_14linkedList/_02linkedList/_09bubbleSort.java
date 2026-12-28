package _01lectures._14linkedList._02linkedList;

public class _09bubbleSort {
    // private void bubbleSort(int row, int col) {
    //     // base case
    //     if (row == 0) {
    //         return;
    //     }

    //     if (col < row) {
    //         Node first = get(col);
    //         Node second = get(col + 1);

    //         if (first.value > second.value) {
    //             // swap
    //             if (first == head) {
    //                 head = second;
    //                 first.next = second.next;
    //                 second.next = first;
    //             } else if (second == tail) {
    //                 Node prev = get(col - 1);
    //                 prev.next = second;
    //                 tail = first;
    //                 first.next = null;
    //                 second.next = first;
    //             } else {
    //                 Node prev = get(col - 1);
    //                 prev.next = second;
    //                 first.next = second.next;
    //                 second.next = first;
    //             }
    //         }

    //         bubbleSort(row, col + 1);
    //     } else {
    //         bubbleSort(row - 1, 0);
    //     }
    // }

    // public Node get(int index) {
    //     Node node = head;
    //     for (int i = 0; i < index; i++) {
    //         node = node.next;
    //     }

    //     return node;
    // }

    // public void insertLast(int val) {
    //     if (tail == null) {
    //         insertFirst(val);
    //         return;
    //     }

    //     Node node = new Node(val);
    //     tail.next = node;
    //     tail = node;
    //     size++;
    // }
}
