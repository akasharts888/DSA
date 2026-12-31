package sliding_window;

import java.util.HashSet;
import java.util.Set;

public class longest_repeating_Char_replace {
    static int characterReplacement(String s, int k) {
        int best = 0;
        Set<Character> charSet = new HashSet<>();
        for (Character c : s.toCharArray()) {
            charSet.add(c);
        }

        for (Character c : charSet) {
            int l = 0;
            int count = 0;

            for (int r = 0; r < s.length(); r++) {
                if (s.charAt(r) == c) {
                    count++;
                }
                while ((r - l + 1) - count > k) {
                    if (s.charAt(l) == c) {
                        count--;
                    }
                    l++;
                }
                best = Math.max(best, r - l + 1);
            }

        }
        return best;
    }

    public static void main(String args[]) {
        // String s = "zxyzxyz";
        // String s = "xxxx";
        String s = "AAABABB";
        int k = 2;

        int result = characterReplacement(s, k);
        System.out.println(result);
    }
}
