public class Remove_Nth_Node_From_End_of_List {
    public static void main(String[] args) {
        ListNode head = new ListNode(0);
        head.next = new ListNode(1);
        head.next.next = new ListNode(2);
        head.next.next.next = new ListNode(3);
        head.next.next.next.next = new ListNode(4);
        head.next.next.next.next.next = new ListNode(5);
        head.next.next.next.next.next.next = new ListNode(6);
        head.next.next.next.next.next.next.next = new ListNode(7);
        head.next.next.next.next.next.next.next.next = new ListNode(8);
        head.next.next.next.next.next.next.next.next.next = new ListNode(9);
        head.next.next.next.next.next.next.next.next.next.next = new ListNode(10);

        // printList(removeNthFromEnd(head, 11));
        // printList(removeNthFromEndPrev(head, 2));
        printList(removeNthFromEndOnePass(head, 2));
    }

    // YT Video - https://www.youtube.com/watch?v=ZQizovB_UdI
    // For understanding the one pass solution.

    // 2 pass solution - 1 pass for calculating the lenght
    // 2nd for removing

    // one solution is this that you find the exact node before the deleting one
    public static ListNode removeNthFromEnd(ListNode head, int n) {
        if (head == null) {
            return null;
        }

        int length = 0;
        ListNode curr = head;
        while (curr != null) {
            length++;
            curr = curr.next;
        }

        // edge case where n == length
        if (n == length) {
            return head.next;
        }

        // try to find the relation between the give n
        // and length to come to the node just before the deleting
        // node
        int targetNode = length - n - 1;
        curr = head;
        for (int i = 0; i < targetNode; i++) {
            curr = curr.next;
        }

        curr.next = curr.next.next;
        return head;
    }

    // here we maintain 2 pointers so we traverse to length - n
    // and have prev on the node before target node and curr on the
    // target node
    public static ListNode removeNthFromEndPrev(ListNode head, int n) {
        if (head == null) {
            return null;
        }

        int length = 0;
        ListNode curr = head;
        while (curr != null) {
            length++;
            curr = curr.next;
        }

        // edge case where n == length
        if (n == length) {
            return head.next;
        }

        int leftLength = length - n;
        curr = head;
        ListNode prev = null;

        while (leftLength > 0) {
            prev = curr;
            curr = curr.next;
            leftLength--;
        }

        // now the prev is at the one node behind the deleting node
        // and curr is on the node that is supposed to be deleted.
        prev.next = curr.next;
        return head;
    }

    public static ListNode removeNthFromEndOnePass(ListNode head, int n) {
        if (head == null) {
            return null;
        }

        ListNode slow = head, fast = head;
        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }

        // if L == n, then if you dry run, the fast will become null
        // so its the same check as l == n - as done above.
        if (fast == null) {
            return head.next;
        }

        // now if since fast has already run n nodes then
        // now for fast only length - n nodes are left to traverse
        // and if we see from the 2 pass solution also - the curr also moves
        // length - n steps only
        while (fast != null && fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }

        slow.next = slow.next.next;
        return head;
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
