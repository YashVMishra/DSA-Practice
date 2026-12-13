import java.util.HashSet;

public class Longest_Substring_Without_Repeating_Characters {
    public static void main(String[] args) {
        String s = "abcabcbb";
        System.out.println(lengthOfLongestSubstring(s));
    }

    // intuition is simple we use a set to keep track of the characters in the
    // current window
    // we expand the window by moving the right pointer
    // if we encounter a duplicate character, we shrink the window by moving the
    // left pointer
    // we keep track of the maximum window size

    // if you write right++ before the maxLength line then remove the +1
    // if you write right++ after the maxLength line then keep the +1
    // and inside the while loop use if and else condition not a second
    // while loop - this is the most important.
    public static int lengthOfLongestSubstring(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }

        HashSet<Character> set = new HashSet<>();
        int left = 0, right = 0;
        int maxLength = Integer.MIN_VALUE;

        while (right < s.length()) {

            if (!set.contains(s.charAt(right))) {
                set.add(s.charAt(right));
                maxLength = Math.max(maxLength, right - left + 1);
                right++;
            } else {
                set.remove(s.charAt(left));
                left++;
            }
        }

        return maxLength;
    }
}
