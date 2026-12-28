package _01lectures._14linkedList._02linkedList;

public class _08leetcode148 {
    // public ListNode sortList(ListNode head) {
    //     // base case
    //     if (head == null || head.next == null) {
    //         return head;
    //     }

    //     ListNode mid = middleNode(head);

    //     ListNode left = sortList(head);
    //     ListNode right = sortList(mid);

    //     return mergeTwoLists(left, right);
    // }

    // public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
    //     ListNode dummyHead = new ListNode();
    //     ListNode tail = dummyHead;

    //     ListNode head1 = list1;
    //     ListNode head2 = list2;

    //     while (head1 != null && head2 != null) {
    //         if (head1.val < head2.val) {
    //             tail.next = head1;
    //             head1 = head1.next;
    //             tail = tail.next;
    //         } else {
    //             tail.next = head2;
    //             head2 = head2.next;
    //             tail = tail.next;
    //         }
    //     }

    //     while (head1 != null) {
    //         tail.next = head1;
    //         head1 = head1.next;
    //         tail = tail.next;
    //     }

    //     while (head2 != null) {
    //         tail.next = head2;
    //         head2 = head2.next;
    //         tail = tail.next;
    //     }

    //     return dummyHead.next;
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

    //     prev.next = null;

    //     return slow;
    // }
}
