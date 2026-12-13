package sliding_window_2_pointer;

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

    public static void main(String[] args) {
        char[] arr = {'c', 'a', 'd', 'b', 'z', 'a', 'b', 'c', 'd' };
        int ans = longestSubstring(arr);
        System.out.println(ans);
    }
}
