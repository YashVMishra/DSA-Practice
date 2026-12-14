public class Longest_Repeating_Character_Replacement {
    public static void main(String[] args) {
        String s = "AABABBA";
        int k = 2;

        System.out.println(characterReplacement(s, k));
        System.out.println(characterReplacementOptimized(s, k));
    }

    // brute force - using all substrings - will give TLE
    // idea is simple - maintain max frequency of character in window, and check if
    // (window size - max frequency character) <= k
    // if yes then it's valid substring, update max length else break
    public static int characterReplacement(String s, int k) {
        if (s == null || s.length() == 0)
            return 0;

        int maxLength = Integer.MIN_VALUE;
        int maxFrequencyChar = 0;
        for (int i = 0; i < s.length(); i++) {
            int[] hashArray = new int[26];

            for (int j = i; j < s.length(); j++) {
                hashArray[s.charAt(j) - 'A']++;
                maxFrequencyChar = Math.max(maxFrequencyChar, hashArray[s.charAt(j) - 'A']);

                int changesRequired = (j - i + 1) - maxFrequencyChar;
                if (changesRequired <= k) {
                    maxLength = Math.max(maxLength, j - i + 1);
                } else {
                    break;
                }
            }
        }

        return maxLength;
    }

    // Core intuition to remember:
    // 1 - window size - maximum frequency = minimum replacements required to make
    // all characters in the window identical.
    // 2 - If replacements > k, shrink the window by moving left.
    // 3- Why the for loop? When shrinking, the character whose frequency was
    // previously maximum might have been removed. So we recalculate the maximum
    // frequency from the entire frequency array.
    // 4 - Why left++? To remove characters from the beginning until the window
    // becomes valid again.
    // 5 - right++ expands the window to explore a potentially longer substring.

    // Important: This implementation recalculates the maximum frequency using the
    // for loop whenever the window shrinks. This is different from the commonly
    // used optimized approach, which maintains a historical maximum frequency and
    // avoids recalculation.
    public static int characterReplacementOptimized(String s, int k) {
        if (s == null || s.length() == 0)
            return 0;

        int left = 0, right = 0, maxLength = Integer.MIN_VALUE, maxFrequencyChar = Integer.MIN_VALUE;
        int[] hashArray = new int[26];

        while (right < s.length()) {
            // Expand the window by including the current character.
            hashArray[s.charAt(right) - 'A']++;

            // Track the maximum frequency of a single character in the current window.
            maxFrequencyChar = Math.max(maxFrequencyChar, hashArray[s.charAt(right) - 'A']);

            // Characters to replace = window size - maximum character frequency.
            // If replacements exceed k, shrink the window from the left.
            while ((right - left + 1) - maxFrequencyChar > k) {
                hashArray[s.charAt(left) - 'A']--;

                // Recalculate maximum frequency because removing the left character
                // might have reduced the previous maximum frequency.
                for (int i = 0; i < 26; i++) {
                    maxFrequencyChar = Math.max(maxFrequencyChar, hashArray[i]);
                }

                left++; // Move left pointer to shrink the window.
            }

            // Update the maximum valid window length.
            if ((right - left + 1) - maxFrequencyChar <= k) {
                maxLength = Math.max(maxLength, (right - left + 1));
            }

            right++; // Expand the window by moving the right pointer.
        }

        return maxLength;
    }
}
