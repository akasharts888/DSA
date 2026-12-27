package two_pointers;

import java.util.Arrays;

public class two_sum_ii {
    static int[] twoSum(int[] numbers, int target) {
        Arrays.sort(numbers);
        int[] result = new int[2];
        int l = 0;
        int r = numbers.length - 1;
        while (l < r) {
            int sum = numbers[l] + numbers[r];
            if (sum > target) {
                r -= 1;
            } else if (sum < target) {
                l += 1;
            } else {
                result[0] = l + 1;
                result[1] = r + 1;
                break;

            }
        }
        return result;
    }

    public static void main(String args[]) {
        int[] nums = { -1, 0 };

        // int[] nums = { 1, 2, 3, 4 };
        int target = -1;
        int[] result = twoSum(nums, target);
        for (int i : result) {
            System.out.println(i);
        }
    }
}
