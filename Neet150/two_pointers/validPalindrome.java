package two_pointers;

public class validPalindrome {
    static boolean isPalindrome(String s) {
        // String new_s = s.replaceAll("\\s+", "");
        // new_s = new_s.replace("?", "");
        String new_s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        // System.out.println(new_s);

        int i = 0;
        int j = new_s.length() - 1;

        while (i < j) {
            // System.out.printf("%s and %s\n", new_s.charAt(i), new_s.charAt(j));
            if (new_s.charAt(i) != new_s.charAt(j)) {
                return false;
            }
            i += 1;
            j -= 1;

        }
        return true;
    }

    public static void main(String args[]) {
        String s = "Was it a car or a cat I saw?";
        // String s = "tab a cat";
        boolean flag = isPalindrome(s);
        System.out.println(flag);
    }
}
