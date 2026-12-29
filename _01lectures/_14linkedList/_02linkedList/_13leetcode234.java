package _01lectures._14linkedList._02linkedList;

public class _13leetcode234 {
    // public boolean isPalindrome(ListNode head) {
    //     ListNode mid = middleNode(head);
    //     ListNode headSecond = reverseList(mid);
    //     ListNode reReverse = headSecond;

    //     // compare both the halves
    //     while (head != null && headSecond != null) {
    //         if (head.val != headSecond.val) {
    //             break;
    //         }

    //         head = head.next;
    //         headSecond = headSecond.next;
    //     }

    //     reverseList(reReverse);

    //     if (head == null || headSecond == null) {
    //         return true;
    //     }

    //     return false;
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
