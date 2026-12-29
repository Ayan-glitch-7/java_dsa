package _01lectures._14linkedList._02linkedList;

public class _14leetcode143 {
    // public void reorderList(ListNode head) {
    //     if (head == null || head.next == null) {
    //         return;
    //     }

    //     ListNode mid = middleNode(head);

    //     ListNode headFirst = head;
    //     ListNode headSecond = reverseList(mid);

    //     // rearrange
    //     while (headFirst != null && headSecond != null) {
    //         ListNode temp = headFirst.next;
    //         headFirst.next = headSecond;
    //         headFirst = temp;

    //         temp = headSecond.next;
    //         headSecond.next = headFirst;
    //         headSecond = temp;
    //     }

    //     // next of tail to null
    //     if (headFirst != null) {
    //         headFirst.next = null;
    //     } else if (headSecond != null) {
    //         headSecond.next = null;
    //     }
    // }

    // public ListNode middleNode(ListNode head) {
    //     ListNode fast = head;
    //     ListNode slow = head;
    //     ListNode prev = null;

    //     while (fast != null && fast.next != null) {
    //         fast = fast.next.next;
    //         prev = slow;
    //         slow = slow.next;
    //     }

    //     return slow;
    // }

    // public ListNode reverseList(ListNode head) {
    //     if (head == null) {
    //         return head;
    //     }

    //     ListNode Prev = null;
    //     ListNode Pres = head;
    //     ListNode Next = Pres.next;

    //     while (Pres != null) {
    //         Pres.next = Prev;
    //         Prev = Pres;
    //         Pres = Next;

    //         if (Next != null) {
    //             Next = Next.next;
    //         }
    //     }

    //     return Prev;
    // }
}
