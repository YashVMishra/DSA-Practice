public class AVLTree {
	private static BSTNode root;

	public static void main(String[] args) {

		// Now for testing purpose we will insert
		// 1000 sorted elements and then check the height of the
		// tree - if its was only BST then height would be very
		// large as the tree will be skewwed - but when inserted
		// in AVL tree the height will be 3 only

		for (int i = 0; i < 1000; i++) {
			root = insert(i);
		}

		System.out.println("Height of the AVL Tree is: " + root.height);
		System.out.println("Is Tree Balanced: " + isBalanced(root));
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

		// insert normally and then rotate
		// this will ultimately return the root node only
		// after all the rotation

		// we are calling this rotate for all the nodes
		// when the condition is met then it will rotate
		// else we are returning the same node if all the
		// if conditions are not met
		return rotate(bstNode);
	}

	private static BSTNode rotate(BSTNode node) {
		// so there are 4 cases to rotate - 2 of them are left heavy
		// and 2 are right heavy

		// left heavy tree check
		// node here is the parent node one
		if (BSTNode.getHeight(node.left) - BSTNode.getHeight(node.right) > 1) {

			// left - left case - have the >= check
			if (BSTNode.getHeight(node.left.left) - BSTNode.getHeight(node.left.right) >= 0) {
				return rightRotate(node);
			}

			// left - right case
			if (BSTNode.getHeight(node.left.left) - BSTNode.getHeight(node.left.right) < 0) {
				node.left = leftRotate(node.left);
				return rightRotate(node);
			}
		}

		// right heavy tree check
		// node here is the parent node one
		if (BSTNode.getHeight(node.left) - BSTNode.getHeight(node.right) < -1) {

			// right - right case - have the <= check
			if (BSTNode.getHeight(node.right.left) - BSTNode.getHeight(node.right.right) <= 0) {
				return leftRotate(node);
			}

			// right - left case
			if (BSTNode.getHeight(node.right.left) - BSTNode.getHeight(node.right.right) > 0) {
				node.right = rightRotate(node.right);
				return leftRotate(node);
			}
		}

		return node;
	}

	private static BSTNode rightRotate(BSTNode p) {

		BSTNode c = p.left;
		BSTNode t = c.right;

		c.right = p;
		p.left = t;

		// Update heights
		p.height = Math.max(
				BSTNode.getHeight(p.left),
				BSTNode.getHeight(p.right)
		) + 1;

		c.height = Math.max(
				BSTNode.getHeight(c.left),
				BSTNode.getHeight(c.right)
		) + 1;

		return c;
	}

	private static BSTNode leftRotate(BSTNode p) {

		BSTNode c = p.right;
		BSTNode t = c.left;

		c.left = p;
		p.right = t;

		// Update heights
		p.height = Math.max(
				BSTNode.getHeight(p.left),
				BSTNode.getHeight(p.right)
		) + 1;

		c.height = Math.max(
				BSTNode.getHeight(c.left),
				BSTNode.getHeight(c.right)
		) + 1;

		return c;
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
}
