package array_hashing;

public class prod_arr_exce_self {
    static int[] productExceptSelf(int[] nums) {
        int[] result = new int[nums.length];
        int total = 1;
        int zeroCount = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                zeroCount++;
            } else {
                total *= nums[i];
            }
        }
        for (int i = 0; i < nums.length; i++) {
            if (zeroCount > 1) {
                result[i] = 0;
            } else if (zeroCount == 1) {
                result[i] = (nums[i] == 0) ? total : 0;
            } else {
                result[i] = total / nums[i];
            }
        }
        return result;
    }

    public static void main(String args[]) {
        // int[] nums = { -1, 0, 1, 2, 3 };
        // int[] nums = { 0, 0 };
        int[] nums = { 1, 2, 4, 6 };
        int[] result = productExceptSelf(nums);
        for (int i : result) {
            System.out.println(i);
        }

    }
}
