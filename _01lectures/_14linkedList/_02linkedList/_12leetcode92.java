package _01lectures._14linkedList._02linkedList;

public class _12leetcode92 {
    // public ListNode reverseBetween(ListNode head, int left, int right) {
    //     if (left == right) {
    //         return head;
    //     }

    //     // skip the first left - 1 nodes
    //     ListNode Prev = null;
    //     ListNode Pres = head;

    //     for (int i = 0; Pres != null && i < left - 1; i++) {
    //         Prev = Pres;
    //         Pres = Pres.next;
    //     }

    //     ListNode last = Prev;
    //     ListNode newEnd = Pres;

    //     // reverse between left and right
    //     ListNode Next = Pres.next;

    //     for (int i = 0; Pres != null && i < right - left + 1; i++) {
    //         Pres.next = Prev;
    //         Prev = Pres;
    //         Pres = Next;

    //         if (Next != null) {
    //             Next = Next.next;
    //         }
    //     }

    //     if (last != null) {
    //         last.next = Prev;
    //     } else {
    //         head = Prev;
    //     }

    //     newEnd.next = Pres;

    //     return head;
    // }
}
