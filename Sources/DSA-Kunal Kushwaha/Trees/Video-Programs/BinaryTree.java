import java.util.Scanner;

public class BinaryTree {

    private static Node root;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        populate(scanner);
        display(root);
    }

    // insert method
    public static void populate(Scanner scanner) {
        System.out.println("Enter the root node vaue: ");
        int rootValue = scanner.nextInt();

        root = new Node(rootValue);
        populateChildren(scanner, root);
    }

    private static void populateChildren(Scanner scanner, Node node) {
        System.out.println("Do you want to add left child of " + node.value);
        boolean leftPresent = scanner.nextBoolean();

        if (leftPresent) {
            System.out.println("Enter the value of the left child of " + node.value + ": ");
            int leftValue = scanner.nextInt();
            node.left = new Node(leftValue);
            populateChildren(scanner, node.left);
        }

        System.out.println("Do you want to add right child of " + node.value);
        boolean rightPresent = scanner.nextBoolean();

        if (rightPresent) {
            System.out.println("Enter the value of the right child of " + node.value + ": ");
            int rightValue = scanner.nextInt();
            node.right = new Node(rightValue);
            populateChildren(scanner, node.right);
        }
    }

    public static void display(Node root) {
        displayHelper(root, "", true);
    }

    private static void displayHelper(Node node, String prefix, boolean isTail) {
        if (node == null) {
            return;
        }

        // Print right child first (appears at the top)
        if (node.right != null) {
            displayHelper(node.right, prefix + (isTail ? "│   " : "    "), false);
        }

        // Print current node
        System.out.println(prefix + (isTail ? "└── " : "┌── ") + node.value);

        // Print left child second (appears at the bottom)
        if (node.left != null) {
            displayHelper(node.left, prefix + (isTail ? "    " : "│   "), true);
        }
    }

}