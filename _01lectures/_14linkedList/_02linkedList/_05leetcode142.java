package _01lectures._14linkedList._02linkedList;

public class _05leetcode142 {
    // public ListNode detectCycle(ListNode head) {
    //     int length = lengthCycle(head);

    //     ListNode f = head;
    //     ListNode s = head;

    //     if (length == 0) {
    //         return null;
    //     }

    //     while (length > 0) {
    //         s = s.next;
    //         length--;
    //     }

    //     while (f != s) {
    //         f = f.next;
    //         s = s.next;
    //     }

    //     return f;
    // }

    // public int lengthCycle(ListNode head) {
    //     ListNode fast = head;
    //     ListNode slow = head;

    //     while (fast != null && fast.next != null) {
    //         fast = fast.next.next;
    //         slow = slow.next;

    //         if (fast == slow) {
    //             // calculate length
    //             ListNode temp = slow;
    //             int length = 0;

    //             do {
    //                 temp = temp.next;
    //                 length++;
    //             } while (temp != slow);

    //             return length;
    //         }
    //     }

    //     return 0;
    // }
}
