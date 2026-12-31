package sliding_window;

import java.util.*;

public class longest_string_w_repeating {

    static boolean isUniqueContiguousSubstring(String sub) {
        if (sub == null || sub.length() <= 1) {
            return true;
        }

        for (int i = 1; i < sub.length(); i++) {
            // Strict +1 check enforces both contiguous order and no duplicates
            if (sub.charAt(i) - sub.charAt(i - 1) != 1) {
                return false;
            }
        }
        return true;
    }

    static int lengthOfLongestSubstring(String s) {
        Set<Character> window = new HashSet<>();
        int best = 0;
        int l = 0;

        for (int r = 0; r < s.length(); r++) {
            char c = s.charAt(r);

            while (window.contains(c)) {
                window.remove(s.charAt(l));
                l++;
            }
            window.add(c);
            best = Math.max(best, r - l + 1);
        }
        return best;
    }

    public static void main(String args[]) {
        // String s = "zxyzxyz";
        // String s = "xxxx";
        String s = "pwwkew";

        int result = lengthOfLongestSubstring(s);
        System.out.println(result);

    }

}
