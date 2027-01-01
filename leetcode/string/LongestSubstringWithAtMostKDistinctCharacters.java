// Given a string, find the length of the longest substring T that contains at most k distinct characters.

// For example, Given s = “eceba” and k = 2,

// T is "ece" which its length is 3.

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithAtMostKDistinctCharacters {
    public int lengthOfLongestSubstringKDistinct(String s, int k) {
        if (k <= 0) {
            return 0;
        }

        Map<Integer, Integer> counts = new HashMap<>();
        int left = 0;
        int length = 0;
        int longest = 0;

        // The offsets count UTF-16 units, but the window length counts code points.
        for (int right = 0; right < s.length();) {
            int next = s.codePointAt(right);
            right += Character.charCount(next);
            counts.merge(next, 1, Integer::sum);
            length++;

            while (counts.size() > k) {
                int first = s.codePointAt(left);
                left += Character.charCount(first);
                if (counts.merge(first, -1, Integer::sum) == 0) {
                    counts.remove(first);
                }
                length--;
            }

            longest = Math.max(longest, length);
        }

        return longest;
    }
}
