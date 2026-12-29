import java.util.HashMap;

public class Copy_List_with_Random_Pointer {
    public static void main(String[] args) {
        Node head = new Node(7);

        head.next = new Node(13);
        head.next.next = new Node(11);
        head.next.next.next = new Node(10);
        head.next.next.next.next = new Node(1);

        // Assign random pointers
        head.random = null;
        head.next.random = head; // 13 → 7
        head.next.next.random = head.next.next.next.next; // 11 → 1
        head.next.next.next.random = head.next.next; // 10 → 11
        head.next.next.next.next.random = head; // 1 → 7

        printList(copyRandomList(head));
    }

    public static Node copyRandomList(Node head) {
        if (head == null) {
            return head;
        }

        // maintain a hashmap for that we can keep the
        // track of old_node --> new_node
        HashMap<Node, Node> map = new HashMap<>();
        Node dummy = new Node(-1);
        Node temp = dummy;
        Node temp_head = head;

        while (temp_head != null) {
            temp.next = new Node(temp_head.val);
            temp = temp.next;

            // mapping the same node but with old to new
            // will help us in assigning random pointers
            map.put(temp_head, temp);
            temp_head = temp_head.next;
        }

        // reassign the values
        temp_head = head;
        temp = dummy.next;

        while (temp_head != null) {

            // now get the random node from the original list
            // then get the corresponding new node and assign it.
            Node oldRandomNode = temp_head.random;
            Node newRandomNode = map.get(oldRandomNode);
            temp.random = newRandomNode;
            temp_head = temp_head.next;
            temp = temp.next;
        }

        return dummy.next;
    }

    public static void printList(Node head) {
        Node curr = head;

        while (curr != null) {
            System.out.print(
                    "[" + curr.val + ", random: " +
                            (curr.random != null ? curr.random.val : "null") + "] -> ");

            curr = curr.next;
        }

        System.out.println("null");
    }
}

class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
