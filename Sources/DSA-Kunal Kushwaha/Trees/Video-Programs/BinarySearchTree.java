public class BinarySearchTree {

	private static BSTNode root;
	private static BSTNode sortedRoot;

	public static void main(String[] args) {
		System.out.println("Is tree is empty: " + BSTNode.isEmpty(root));
		System.out.println("Is Sorted Array tree is empty: " + BSTNode.isEmpty(sortedRoot));
		System.out.println("Enter root node value: ");

		int[] nums = { 19, 21, 15, 17, 20, 18 };
		for (int num : nums) {
			root = insert(num);
		}

		int[] numsSorted = { 10, 15, 17, 18, 19, 20, 21 };
		insertSorted(numsSorted);

		System.out.println("Is tree is empty: " + BSTNode.isEmpty(root));
		System.out.println("Height of Root Node is: " + BSTNode.getHeight(root));
		System.out.println("Is Tree Balanced: " + isBalanced(root));

		System.out.println("Is Sorted Array tree is empty: " + BSTNode.isEmpty(sortedRoot));
		System.out.println("Height of Sorted Root Node is: " + BSTNode.getHeight(sortedRoot));
		System.out.println("Is Sorted Array Tree Balanced: " + isBalanced(sortedRoot));

		display(root);
		display(sortedRoot);

		// Traversals
		System.out.print("In-Order Traversal: ");
		inOrder(root);
		System.out.println();

		System.out.print("Pre - Order Traversal: ");
		preOrder(root);
		System.out.println();

		System.out.print("Post - Order Traversal: ");
		postOrder(root);
	}

	public static void insertSorted(int[] nums) {
		sortedRoot = insertSorted(nums, 0, nums.length);
	}

	private static BSTNode insertSorted(int[] nums, int start, int end) {
		if (start >= end) {
			return null;
		}

		int mid = start + (end - start) / 2;

		BSTNode node = new BSTNode(nums[mid]);
		node.left = insertSorted(nums, start, mid);
		node.right = insertSorted(nums, mid + 1, end);

		// Update height
		node.height = Math.max(
				BSTNode.getHeight(node.left),
				BSTNode.getHeight(node.right)
		) + 1;

		return node;
	}

	public static BSTNode insert(int value) {
		return insertChildren(value, root);
	}

	private static BSTNode insertChildren(int value, BSTNode bstNode) {
		if (bstNode == null) {
			return new BSTNode(value);
		}

		if (value < bstNode.getValue()) {
			bstNode.left = insertChildren(value, bstNode.left);
		} else if (value > bstNode.getValue()) {
			bstNode.right = insertChildren(value, bstNode.right);
		}

		// Update height
		bstNode.height = Math.max(
				BSTNode.getHeight(bstNode.left),
				BSTNode.getHeight(bstNode.right)
		) + 1;

		return bstNode;
	}

	public static void display(BSTNode root) {
		displayHelper(root, "", true);
	}

	private static void displayHelper(BSTNode node, String prefix, boolean isTail) {
		if (node == null) {
			return;
		}

		// Print right child first (appears at the top)
		if (node.right != null) {
			displayHelper(node.right, prefix + (isTail ? "│   " : "    "), false);
		}

		// Print current node
		System.out.println(prefix + (isTail ? "└── " : "┌── ") + node.getValue());

		// Print left child second (appears at the bottom)
		if (node.left != null) {
			displayHelper(node.left, prefix + (isTail ? "    " : "│   "), true);
		}
	}

	public static boolean isBalanced(BSTNode node) {
		if (node == null) {
			return true;
		}

		int leftHeight = BSTNode.getHeight(node.left);
		int rightHeight = BSTNode.getHeight(node.right);

		return Math.abs(leftHeight - rightHeight) <= 1
				&& isBalanced(node.left)
				&& isBalanced(node.right);
	}

	// Traversals
	public static void preOrder(BSTNode node) {
		if (node == null) {
			return;
		}

		System.out.print(node.getValue() + " ");
		preOrder(node.left);
		preOrder(node.right);
	}

	public static void inOrder(BSTNode node) {
		if (node == null) {
			return;
		}

		inOrder(node.left);
		System.out.print(node.getValue() + " ");
		inOrder(node.right);
	}

	public static void postOrder(BSTNode node) {
		if (node == null) {
			return;
		}

		postOrder(node.left);
		postOrder(node.right);
		System.out.print(node.getValue() + " ");
	}
}

