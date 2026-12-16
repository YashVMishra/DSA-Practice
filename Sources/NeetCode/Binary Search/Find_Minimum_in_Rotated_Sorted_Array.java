import java.util.Arrays;

public class Find_Minimum_in_Rotated_Sorted_Array {
    public static void main(String[] args) {
        int[] nums = new int[] { 3, 4, 5, 1, 2 };
        System.out.println(findMin(nums));
        System.out.println(findMinBinarySearch(nums));
        System.out.println(findMinSorting(nums));
    }

    // simple approach of iterating over the array and finding the min
    public static int findMin(int[] nums) {
        int minElement = Integer.MAX_VALUE;

        for (int num : nums) {
            minElement = Math.min(minElement, num);
        }

        return minElement;
    }

    // simple approach of sorting the array and returning the first element
    public static int findMinSorting(int[] nums) {
        Arrays.sort(nums);

        return nums[0];
    }

    // YT Video - https://www.youtube.com/watch?v=Jin6vO0MdzY
    // simple approach of sorting the array and returning the first element
    public static int findMinBinarySearch(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        // dont check for left <= right - cause there will come a
        // point where left and right will be equal and then the loop
        // will never terminate.
        while (left < right) {
            int mid = left + (right - left) / 2;

            // in a sorted array the right element is always greater than the left
            // element. if the mid element is greater than the right element it means the
            // pivot element is to the right of mid
            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                // very important if the above if condition is false
                // then mid is our potential answer
                right = mid;
            }
        }

        return nums[right];
    }
}
