public class Merge_Two_Sorted_Lists {
    public static void main(String[] args) {
        ListNode head1 = new ListNode(0);
        head1.next = new ListNode(2);
        head1.next.next = new ListNode(4);
        head1.next.next.next = new ListNode(7);

        ListNode head2 = new ListNode(0);
        head2.next = new ListNode(1);
        head2.next.next = new ListNode(2);
        head2.next.next.next = new ListNode(3);
        head2.next.next.next.next = new ListNode(4);
        head2.next.next.next.next.next = new ListNode(5);

        printList(mergeTwoLists(head1, head2));
    }

    // YT Video - https://www.youtube.com/watch?v=RreHsOfi14w

    // First a simple approach is to store a all the LL values
    // sorted wise in an List and then make a new LL out of it

    // Other way is try simulate what the question is asking and
    // how with a use of dummy node, we can make it happen
    // Make one dummy node and give it any value, and then assign that to temp
    // variable as this is done so that at last we can just return the dummy.next
    // for the head one
    // and we will move temp forward.

    // then do a simple comparison between head1 and head2 and
    // add the smaller value to the temp.next

    // make sure to update the pointers to next, temp will move irrespective
    // of the values of head1 and head2, while head1 and head2 will move as per the
    // smaller value comparsion

    // after the while loop - one list will be exhausted or all nodes attached in
    // the
    // sorted list then at last we can just attach the remaining list to the
    // temp.next - no need to iterate over it

    // finally return dummy.next
    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null)
            return list2;
        if (list2 == null)
            return list1;

        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;

        ListNode head1 = list1;
        ListNode head2 = list2;

        while (head1 != null && head2 != null) {
            if (head1.val < head2.val) {
                temp.next = head1;
                head1 = head1.next;
            } else {
                temp.next = head2;
                head2 = head2.next;
            }

            temp = temp.next;
        }

        if (head1 != null) {
            temp.next = head1;
        }

        if (head2 != null) {
            temp.next = head2;
        }

        return dummy.next;
    }

    public static void printList(ListNode head) {
        ListNode curr = head;

        while (curr != null) {
            System.out.print(curr.val + " -> ");
            curr = curr.next;
        }

        System.out.println("null");
    }
}
