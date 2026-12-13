package sliding_window_2_pointer;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithoutRepeatingChar {
    public static int longestSubstring(char[] s) {
        int n = s.length;
        int maxLen = 0;
        for (int i = 0; i < n; i++) {
            int[] hash = new int[256];
            for (int j = i; j < n; j++) {
                if (hash[s[j]] == 1) break;
                int len = j - i + 1;
                maxLen = Math.max(len, maxLen);
                hash[s[j]] = 1;
            }
        }
        return maxLen;
    }

    public static int longestSubstringOptimal(char[] s) {
        Map<Character, Integer> lastSeen = new HashMap<>();
        int left = 0;
        int maxLen = 0;
        int n = s.length;
        for (int right = 0; right < n; right++) {
            char current = s[right];
            if (lastSeen.containsKey(s[right]) && lastSeen.get(s[right]) >= left) {
                left = lastSeen.get(s[right]) + 1;
            }
            lastSeen.put(current, right);

            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    public static void main(String[] args) {
        char[] arr = {'c', 'a', 'd', 'b', 'z', 'a', 'b', 'c', 'd' };
        System.out.println(longestSubstring(arr));
        System.out.println(longestSubstringOptimal(arr));
    }
}
