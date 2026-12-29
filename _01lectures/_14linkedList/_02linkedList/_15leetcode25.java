package _01lectures._14linkedList._02linkedList;

public class _15leetcode25 {
    // public ListNode reverseKGroup(ListNode head, int k) {
    //     if (k <= 1 || head == null) {
    //         return head;
    //     }

    //     ListNode prev = null;
    //     ListNode pres = head;

    //     while (true) {
    //         ListNode temp = pres;

    //         for (int i = 0; i < k; i++) {
    //             if (temp == null) {
    //                 return head;
    //             }

    //             temp = temp.next;
    //         }

    //         ListNode last = prev;
    //         ListNode newEnd = pres;
    //         ListNode next = pres.next;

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

    //         if (pres == null) {
    //             break;
    //         }

    //         prev = newEnd;
    //     }

    //     return head;
    // }
}
