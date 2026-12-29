package _01lectures._14linkedList._02linkedList;

public class _16geekforgeeks {
    // public Node kAltReverse(Node head, int k) {
    //     if (k <= 1 || head == null) {
    //         return head;
    //     }

    //     Node prev = null;
    //     Node pres = head;

    //     while (pres != null) {
    //         Node temp = pres;

    //         for (int i = 0; i < k; i++) {
    //             if (temp == null) {
    //                 return head;
    //             }

    //             temp = temp.next;
    //         }

    //         Node last = prev;
    //         Node newEnd = pres;
    //         Node next = pres.next;

    //         for (int i = 0; pres != null && i < k; i++) {
    //             pres.next = prev;
    //             prev = pres;
    //             pres = next;

    //             if (next != null) {
    //                 next = next.next;
    //             }
    //         }

    //         if (last != null) {
    //             last.next = prev;
    //         } else {
    //             head = prev;
    //         }

    //         newEnd.next = pres;

    //         // skip the k nodes
    //         for (int i = 0; pres != null && i < k; i++) {
    //             prev = pres;
    //             pres = pres.next;
    //         }
    //     }

    //     return head;
    // }
}
