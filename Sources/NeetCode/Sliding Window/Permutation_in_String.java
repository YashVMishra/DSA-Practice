import java.util.Arrays;

public class Permutation_in_String {
    public static void main(String[] args) {
        String s1 = "ab";
        String s2 = "eidbaooo";

        System.out.println(checkInclusion(s1, s2));
        System.out.println(checkInclusionSlidingWindow(s1, s2));
    }

    // here the approach is that we sort the s1 string
    // and then we always take the substrings from s2 of length
    // of s1 ans compare if those are equal to s1 or not
    // like s1 = "ab" & s2 = "eidbaooo"
    // then first we take "ei", we sort it and then check
    // similarly we do this for "id" & "db" & "ba" & "ao" & "oo" & "oo"
    // and in case we find any match with s1, we return true
    // else return false
    public static boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }

        // converting to array and then sorting
        char[] s1Array = s1.toCharArray();
        Arrays.sort(s1Array);
        String s1Sorted = new String(s1Array);

        // Imp - to go till <= s2.length() - s1.length()
        // if you till < s2.length() - s1.length()
        // then last substring we will miss
        for (int i = 0; i <= s2.length() - s1.length(); i++) {
            String str = s2.substring(i, i + s1.length());

            // same as s1
            char[] sbArray = str.toCharArray();
            Arrays.sort(sbArray);
            String sbSorted = new String(sbArray);

            if (s1Sorted.equals(sbSorted)) {
                return true;
            }
        }

        return false;
    }

    // here the approach is that instead of sorting every substring
    // of s2 and comparing it with s1, we maintain the frequency
    // of each character using an integer array of size 26
    //
    // first we calculate the frequency of each character in s1
    // and store it in s1Frequency array
    //
    // then we use two pointers left and right to maintain a
    // sliding window over s2, whose size will always be equal
    // to the length of s1
    //
    // as we move the right pointer, we keep increasing the frequency
    // of the character at the right pointer in s2Frequency
    //
    // now if the window size becomes greater than s1.length(),
    // we remove the character at the left pointer from s2Frequency
    // and move the left pointer one step ahead
    //
    // this ensures that our window size never exceeds s1.length()
    //
    // whenever the window size becomes equal to s1.length(),
    // we compare the frequency arrays of s1 and the current window
    //
    // if both frequency arrays are equal, it means that the current
    // window contains exactly the same characters as s1, meaning
    // it is a permutation of s1, so we return true
    //
    // if we finish traversing s2 without finding any matching window,
    // we return false
    public static boolean checkInclusionSlidingWindow(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }

        int[] s1Frequncey = new int[26];
        for (char ch : s1.toCharArray()) {
            s1Frequncey[ch - 'a']++;
        }

        int[] s2Frequency = new int[26];
        int left = 0, right = 0;

        while (right < s2.length()) {
            s2Frequency[s2.charAt(right) - 'a']++;

            if ((right - left + 1) > s1.length()) {
                s2Frequency[s2.charAt(left) - 'a']--;
                left++;
            }

            if ((right - left + 1) == s1.length()) {
                if (Arrays.equals(s1Frequncey, s2Frequency)) {
                    return true;
                }
            }

            right++;
        }

        return false;
    }
}
