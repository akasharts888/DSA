package array_hashing;

import java.util.*;

public class encode_decode {
    static String encode(List<String> strs) {
        String result = new String();

        for (String str : strs) {
            int num = str.length();
            result += num;
            result += '#';
            result += str;
        }
        return result;
    }

    static List<String> decode(String str) {
        List<String> strs = new ArrayList<>();

        int i = 0;
        while (i < str.length()) {
            int j = i;
            while (str.charAt(j) != '#') {
                j++;
            }
            int num = Integer.parseInt(str.substring(i, j));
            String word = str.substring(j + 1, j + 1 + num);
            strs.add(word);

            // Move i to the start of the next encoded chunk
            i = j + 1 + num;
        }
        return strs;

    }

    public static void main(String args[]) {
        // List<String> strs = List.of("");
        List<String> strs = List.of("Hello", "World");
        String encode_result = encode(strs);
        System.out.printf("Ecoded result is %s", encode_result);
        List<String> decode_result = decode(encode_result);
        System.out.printf("Decoded result is %s", decode_result);
    }
}
