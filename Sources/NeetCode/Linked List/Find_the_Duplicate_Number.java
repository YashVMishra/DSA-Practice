import java.util.HashSet;
import java.util.Set;

public class Find_the_Duplicate_Number {
    public static void main(String[] args) {
        int[] nums = new int[] { 2, 5, 9, 6, 9, 3, 8, 9, 7, 1 };
        System.out.println(findDuplicateExtraSpace(nums));
        System.out.println(findDuplicatet(nums));
        System.out.println(findDuplicateCyclicSort(nums));
    }

    // YT Video - https://www.youtube.com/watch?v=49HrEGt6D2s&t=1407s

    // first simple approach of using an extra space
    public static int findDuplicateExtraSpace(int[] nums) {
        if (nums == null) {
            return -1;
        }

        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (set.contains(num)) {
                return num;
            }

            set.add(num);
        }

        return -1;
    }

    // think in terms of Cyclic Sort - also not accepted
    // as description say not to modify the array
    public static int findDuplicateCyclicSort(int[] nums) {
        if (nums == null) {
            return -1;
        }

        int index = 0;
        while (index < nums.length) {
            int rightIndex = nums[index] - 1;

            if (nums[rightIndex] != nums[index]) {
                swap(nums, rightIndex, index);
            } else { // imp lines
                index++; // Move to the next slot once nums[index] is settled
            }
        }

        for (int i = 0; i < nums.length; i++) {
            if (i != nums[i] - 1) {
                return nums[i];
            }
        }

        return -1;
    }

    // now the approach where we dont modify the array
    // and do in O(1) extra space - is to use
    // slow and fast pointers - similar to LL
    // just consider the next element for the current
    // element is nums[index] means
    // Ex: [3, 1, 3, 4, 2]
    // Start at index 0: nums is 3 → jump to index 3.
    // At index 3: nums is 4 → jump to index 4.
    // At index 4: nums is 2 → jump to index 2.
    // At index 2: nums is 3 → jump back to index 3!

    // Important why first element or index 0 is outside the cycle
    // Why index 0 is always outside the cycle. Since all values
    // are between 1 and n, no element can ever point back to index 0.
    // Index 0 acts purely as the starting head of your linked list.

    // and this if you return slow when the do - while loop ends
    // then it will show that cycle exists but will not always give the
    // index/value from where the cycle start - so for that similar
    // to LL 2 in leetcode - make the slow pointer head again and then start
    // from there and move both fast and slow one step and now
    // when they meet that will be always be the starting point of the cycle
    public static int findDuplicatet(int[] nums) {
        if (nums == null) {
            return -1;
        }

        int slow = nums[0];
        int fast = nums[0];

        // using do while cause min we want it to run
        // one time - as starting with while - will
        // make the condition false at the first try
        // as we have initialized both the slow and fast
        // with the same value.
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        // to find the starting point of the cycle
        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        return slow;
    }

    private static void swap(int[] nums, int index1, int index2) {
        int temp = nums[index1];
        nums[index1] = nums[index2];
        nums[index2] = temp;
    }
}
