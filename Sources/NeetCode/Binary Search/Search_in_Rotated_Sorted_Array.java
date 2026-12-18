public class Search_in_Rotated_Sorted_Array {
    public static void main(String[] args) {
        int[] nums = new int[] { 4, 5, 6, 7, 0, 1, 2 };
        int target = 9;

        System.out.println(search(nums, target));
    }

    // YT Video - https://www.youtube.com/watch?v=U1VsdRgVevY&t=261s

    // first use the logic of Minimum in Rotated Sorted Array, find the pivot
    // then use the logic of Binary Search to find the target
    // from leftmost element to pivotIndex - 1, and from pivot index to rightmost
    // element
    public static int search(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return -1;
        }

        int pivotIndex = minElementIndex(nums);
        int ans = binarySearch(nums, target, 0, pivotIndex - 1);
        if (ans != -1) {
            return ans;
        }

        ans = binarySearch(nums, target, pivotIndex, nums.length - 1);
        return ans;
    }

    private static int binarySearch(int[] nums, int target, int left, int right) {
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return -1;
    }

    private static int minElementIndex(int[] nums) {
        int left = 0, right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return right;
    }
}
