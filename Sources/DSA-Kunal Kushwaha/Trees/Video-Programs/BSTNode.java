public class BSTNode {
	private int value;
	BSTNode left;
	BSTNode right;
	int height;

	BSTNode(int value) {
		this.value = value;
	}

	public int getValue() {
		return this.value;
	}

	public static int getHeight(BSTNode bstNode) {
		if (bstNode == null) {
			return -1;
		}

		return bstNode.height;
	}

	public static boolean isEmpty(BSTNode rootBstNode) {
		return rootBstNode == null;
	}
}
