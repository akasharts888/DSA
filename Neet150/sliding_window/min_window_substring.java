package sliding_window;

import java.util.*;

public class min_window_substring {
    static String minWindow(String s, String t) {
        if (t.isEmpty())
            return "";

        Map<Character, Integer> countT = new HashMap<>();
        Map<Character, Integer> window = new HashMap<>();

        for (Character c : t.toCharArray()) {
            countT.put(c, countT.getOrDefault(c, 0) + 1);
        }

        int have = 0, need = countT.size();
        int[] res = { -1, -1 };
        int resLen = Integer.MAX_VALUE;
        int l = 0;

        System.out.printf("START | s=\"%s\" t=\"%s\" | need=%d | countT=%s%n", s, t, need, countT);
        System.out.println("---------------------------------------------------------------------------");

        for (int r = 0; r < s.length(); r++) {
            char c = s.charAt(r);
            window.put(c, window.getOrDefault(c, 0) + 1);

            boolean matchedNow = false; // Part of config
            if (countT.containsKey(c) && window.get(c).equals(countT.get(c))) {
                have++;
                matchedNow = true; // Part of config
            }

            String currentWin = s.substring(l, r + 1); // Part of config
            System.out.printf(
                    "EXPAND | r=%d ('%c') | win=[%d..%d] \"%s\" | have=%d/%d%s | best=%s (len=%s)%n",
                    r,
                    c,
                    l,
                    r,
                    currentWin,
                    have,
                    need,
                    matchedNow ? " [MATCH+]" : "",
                    res[0] == -1 ? "none" : "\"" + s.substring(res[0], res[1] + 1) + "\"",
                    resLen == Integer.MAX_VALUE ? "INF" : String.valueOf(resLen));

            while (have == need) {
                int curLen = r - l + 1; // Part of config
                boolean updatedBest = false; // Part of config
                if ((r - l + 1) < resLen) {
                    resLen = r - l + 1;
                    res[0] = l;
                    res[1] = r;
                }
                char leftChar = s.charAt(l);
                int prevLeftCount = window.get(leftChar); // Part of config
                window.put(leftChar, window.get(leftChar) - 1);

                boolean brokeMatch = false; // Part of config
                if (countT.containsKey(leftChar) && window.get(leftChar) < countT.get(leftChar)) {
                    have--;
                    brokeMatch = true; // Part of config
                }

                System.out.printf(
                        "  SHRINK | cand=\"%s\" (len=%d)%s | drop '%c' at l=%d (%d->%d) | l->%d | have=%d/%d%s%n",
                        s.substring(l, r + 1),
                        curLen,
                        updatedBest ? " [NEW BEST]" : "",
                        leftChar,
                        l,
                        prevLeftCount,
                        prevLeftCount - 1,
                        l + 1,
                        have,
                        need,
                        brokeMatch ? " [MATCH-]" : "");
                l++;
            }
        }
        return resLen == Integer.MAX_VALUE ? "" : s.substring(res[0], res[1] + 1);
    }

    public static void main(String args[]) {
        // String s = "x";
        // String t = "xx";
        // String s = "xyz";
        // String t = "xyz";
        String s = "OUZODYXAZV";
        String t = "XYZ";

        String result = minWindow(s, t);
        System.out.println(result);
    }
}
