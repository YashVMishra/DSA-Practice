public class Add_Two_Numbers {
    public static void main(String[] args) {
        ListNode head2 = new ListNode(9);
        head2.next = new ListNode(9);
        head2.next.next = new ListNode(9);
        head2.next.next.next = new ListNode(9);
        head2.next.next.next.next = new ListNode(9);
        head2.next.next.next.next.next = new ListNode(9);
        head2.next.next.next.next.next.next = new ListNode(9);

        ListNode head1 = new ListNode(9);
        head1.next = new ListNode(9);
        head1.next.next = new ListNode(9);
        head1.next.next.next = new ListNode(9);

        printList(addTwoNumbers(head1, head2));
        printList(addTwoNumbersConcise(head1, head2));
    }

    // Logic is very simple, try to simulate what is given in the
    // question, make sure that to have the carry and remainder check
    // for all values and at last the carry check
    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        if (l1 == null) {
            return l2;
        }

        if (l2 == null) {
            return l1;
        }

        ListNode head1 = l1;
        ListNode head2 = l2;
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;
        int carry = 0, remainder = 0;

        while (head1 != null && head2 != null) {
            int val1 = head1.val;
            int val2 = head2.val;

            int sum = val1 + val2 + carry;
            remainder = sum % 10;
            carry = sum / 10;
            temp.next = new ListNode(remainder);

            temp = temp.next;
            head1 = head1.next;
            head2 = head2.next;
        }

        while (head1 != null) {
            int val1 = head1.val;

            int sum = val1 + carry;
            remainder = sum % 10;
            carry = sum / 10;
            temp.next = new ListNode(remainder);

            temp = temp.next;
            head1 = head1.next;
        }

        while (head2 != null) {
            int val2 = head2.val;

            int sum = val2 + carry;
            remainder = sum % 10;
            carry = sum / 10;
            temp.next = new ListNode(remainder);

            temp = temp.next;
            head2 = head2.next;
        }

        if (carry > 0) {
            temp.next = new ListNode(carry);
        }

        return dummy.next;
    }

    // same logic as above - just a more concise and
    // better code
    public static ListNode addTwoNumbersConcise(ListNode l1, ListNode l2) {
        if (l1 == null) {
            return l2;
        }

        if (l2 == null) {
            return l1;
        }

        ListNode head1 = l1;
        ListNode head2 = l2;
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;
        int carry = 0, remainder = 0;

        // iterate till either of the 3 conditions is true
        // handle the head and val of pointer using null check.
        while (head1 != null || head2 != null || carry != 0) {
            int val1 = head1 == null ? 0 : head1.val;
            int val2 = head2 == null ? 0 : head2.val;

            int sum = val1 + val2 + carry;
            remainder = sum % 10;
            carry = sum / 10;

            temp.next = new ListNode(remainder);
            temp = temp.next;

            head1 = head1 != null ? head1.next : null;
            head2 = head2 != null ? head2.next : null;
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
