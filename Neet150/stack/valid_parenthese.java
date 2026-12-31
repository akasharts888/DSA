package stack;

import java.util.*;

public class valid_parenthese {
    static boolean isValid(String s) {
        Deque<Character> bucket = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(' || ch == '{' || ch == '[') {
                bucket.push(ch);
            } else {
                if (bucket.isEmpty()) {
                    return false;
                }
                char pch = bucket.pop();
                boolean matches = (ch == ')' && pch == '(')
                        || (ch == '}' && pch == '{')
                        || (ch == ']' && pch == '[');

                if (!matches) {
                    return false;
                }
            }
        }
        return bucket.isEmpty();
    }

    public static void main(String args[]) {
        String s = "([{}]";
        boolean result = isValid(s);
        System.out.println(result);
    }
}
