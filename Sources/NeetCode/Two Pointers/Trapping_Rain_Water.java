public class Trapping_Rain_Water {
    public static void main(String[] args) {
        int[] height = new int[] { 0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1 };
        System.out.println(trap(height));
    }

    // using prefix and suffix arrays
    public static int trap(int[] height) {
        if (height == null || height.length == 0) {
            return 0;
        }

        int length = height.length;
        int[] prefixMaxHeight = new int[length];
        int[] suffixMaxHeight = new int[length];
        prefixMaxHeight[0] = height[0];
        suffixMaxHeight[length - 1] = height[length - 1];

        // calculating prefix max height
        for (int i = 1; i < length; i++) {
            prefixMaxHeight[i] = Math.max(prefixMaxHeight[i - 1], height[i]);
        }

        // calculating suffix max height
        for (int i = length - 2; i >= 0; i--) {
            suffixMaxHeight[i] = Math.max(suffixMaxHeight[i + 1], height[i]);
        }

        int totalWaterTrapped = 0;
        for (int i = 0; i < length; i++) {
            totalWaterTrapped += Math.min(prefixMaxHeight[i], suffixMaxHeight[i]) - height[i];
        }

        return totalWaterTrapped;
    }

    // using 2 pointer approach
    // The golden rule:
    // - If leftMax < rightMax, process the left side.
    // - Otherwise, process the right side.
    // Because the smaller maximum boundary determines the water level, and we can
    // calculate that side without knowing anything more about the other side.

    // One-line interview explanation:
    // "We compare leftMax and rightMax rather than the current heights because the
    // amount of water trapped depends on the maximum boundaries on both sides. When
    // one maximum is smaller, we know that side determines the water level, so we
    // can safely process it."
    public static int trap_two_pointers(int[] height) {
        if (height == null || height.length == 0) {
            return 0;
        }

        int totalWaterTrapped = 0;
        int length = height.length;
        int left = 0, right = length - 1;
        int leftMax = 0, rightMax = 0;

        while (left < right) {
            leftMax = Math.max(leftMax, height[left]);
            rightMax = Math.max(rightMax, height[right]);

            if (leftMax < rightMax) {
                totalWaterTrapped += leftMax - height[left];
                left++;
            } else {
                totalWaterTrapped += rightMax - height[right];
                right--;
            }
        }

        return totalWaterTrapped;
    }
}