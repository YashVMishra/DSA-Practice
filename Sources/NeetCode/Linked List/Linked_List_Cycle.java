public class Linked_List_Cycle {
    public static void main(String[] args) {
        ListNode head = new ListNode(0);
        head.next = new ListNode(1);
        head.next.next = new ListNode(2);
        head.next.next.next = new ListNode(3);
        head.next.next.next.next = new ListNode(4);
        // head.next.next.next.next.next = head;

        System.out.println(hasCycle(head));
    }

    public static boolean hasCycle(ListNode head) {
        if (head == null) {
            return false;
        }

        ListNode slow = head;
        ListNode fast = head;

        // here && condition will be there as
        // on doing next.next - eventually if there is not cycle
        // so you will end up at null that lastNode.next or the lastNode
        // itself, so we enter the loop always when fast is not null
        // fast.next is not null - means if we are on the last node or we have
        // reached the end of the list (lastNode.next)
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }

        return false;
    }
}
