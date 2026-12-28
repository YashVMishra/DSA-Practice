import java.util.Stack;

public class Reorder_List {
    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        // head.next.next.next = new ListNode(4);
        // head.next.next.next.next = new ListNode(5);

        // reorderList(head);
        reorderListStack(head);
        printList(head);
    }

    // YT Video - https://www.youtube.com/watch?v=7cp_HR1BT1E&t=1963s
    // Imp see - diff approaches.

    // intuition is like this -
    // find the middle of the LL and then reverse the second half
    // then the first node of the reversed one is the one
    // that will be linked to the first element and then we have
    // do the simulation as given in the problem.
    public static void reorderList(ListNode head) {
        if (head == null) {
            return;
        }

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode secondHead = slow.next;
        slow.next = null;

        secondHead = reverseLL(secondHead);

        ListNode temp1 = head;
        ListNode temp2 = secondHead;

        while (temp1 != null && temp2 != null) {
            ListNode nextNode1 = temp1.next;
            ListNode nextNode2 = temp2.next;

            temp1.next = temp2;
            temp2.next = nextNode1;

            temp1 = nextNode1;
            temp2 = nextNode2;
        }
    }

    public static ListNode reverseLL(ListNode node) {
        if (node == null) {
            return null;
        }

        ListNode prev = null;
        ListNode curr = node;

        while (curr != null) {
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }

        return prev;
    }

    // here our main concern is to get the last nodes in reverse order
    // so for this we can use the stack and we will pop only the half of
    // the elements
    public static void reorderListStack(ListNode head) {
        if (head == null) {
            return;
        }

        Stack<ListNode> stack = new Stack<>();
        ListNode curr = head;
        while (curr != null) {
            stack.add(curr);
            curr = curr.next;
        }

        curr = head;
        int halfStackSize = stack.size() / 2;
        while (halfStackSize > 0) {
            ListNode topNode = stack.pop();
            ListNode nextNode = curr.next;

            curr.next = topNode;
            topNode.next = nextNode;

            curr = nextNode;
            halfStackSize--;
        }

        // if you dry run this then the last element
        // will form the loop with itself
        // so doing the next of it to null
        curr.next = null;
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
