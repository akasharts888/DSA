package array_hashing;

import java.util.*;

public class longest_consecutive {
    static int longestConsecutive2(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        Arrays.sort(nums);

        Map<Integer, Integer> seqs = new HashMap<Integer, Integer>();
        int first = nums[0];
        int prev = nums[0];
        int next = nums[0];
        int i = 1;

        int tempCount = 1;
        seqs.put(first, tempCount);
        while (i < nums.length && next < nums[nums.length - 1]) {
            int num = nums[i];
            next += 1;
            // System.err.printf("num is %s, prev is %s, next is %s and index is %s\n", num,
            // prev, next, i);
            if (num == prev) {
                next -= 1;
            } else if (num == next) {
                tempCount += 1;
                seqs.put(first, tempCount);
                prev = num;
            } else {
                tempCount = 1;
                first = num;
                prev = num;
                next = num;
                seqs.put(first, tempCount);
            }
            i += 1;
        }
        int longest = 0;
        System.out.println(seqs.values());
        for (int j : seqs.values()) {
            longest = Math.max(j, longest);
        }
        return longest;
    }

    static int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        Set<Integer> seen = new HashSet<>();

        for (int num : nums) {
            seen.add(num);
        }

        int longest = 0;

        for (int num : nums) {
            if (!seen.contains(num - 1)) {
                int length = 1;

                while (seen.contains(num + length)) {
                    length++;
                }

                longest = Math.max(longest, length);
            }
        }
        return longest;
    }

    public static void main(String args[]) {
        // int[] nums = { 100, 99, 50, 98, 1, 97 };
        // int[] nums = { 0, 3, 2, 5, 4, 6, 1, 1 };
        int[] nums2 = { 2, 20, 4, 10, 3, 4, 5 };
        int result2 = longestConsecutive2(nums2);

        System.out.println(result2);

        int[][] testCases = {
                { 0, 3, 2, 5, 4, 6, 1, 1 }, // expected: 7
                { 2, 20, 4, 10, 3, 4, 5 }, // expected: 4
                {}, // expected: 0
                { 42 }, // expected: 1
                { 7, 7, 7, 7 }, // expected: 1
                { -2, -1, 0, 1, 5 }, // expected: 4
                { 10, 11, 12, 1, 2, 3 }, // expected: 3
                { 100, 99, 50, 98, 1, 97 }, // expected: 4
                { 9, 1, 4, 7, 3, -1, 0, 5, 8, -1, 6 } // expected: 7
        };

        for (int[] nums : testCases) {
            int result = longestConsecutive(nums);
            System.out.println(result);
        }

    }
}
