package divide_and_conquer.binary_search;

public class min_rotated_sorted_array {
    static int findMinR(int[] nums, int l, int r, int res) {
        if (l > r) {
            return res;
        }

        if (nums[l] < nums[r]) {
            res = Math.min(res, nums[l]);
            return res;
        }

        int m = l + (r - l) / 2;
        res = Math.min(res, nums[m]);

        if (nums[m] >= nums[l]) {
            return findMinR(nums, m + 1, r, res);
        } else {
            return findMinR(nums, l, m - 1, res);
        }
    }

    static int findMin(int[] nums) {
        return findMinR(nums, 0, nums.length - 1, nums[0]);
        // int l = 0;
        // int r = nums.length - 1;
        // int res = nums[0];
        // while (l <= r) {
        // if (nums[l] < nums[r]) {
        // res = Math.min(res, nums[l]);
        // break;
        // }

        // int m = l + (r - l) / 2;

        // res = Math.min(res, nums[m]);
        // if (nums[m] >= nums[l]) {
        // l = m + 1;
        // } else {
        // r = m - 1;
        // }
        // }
        // return res;
    }

    public static void main(String args[]) {
        int nums[] = { 3, 4, 5, 6, 1, 2 };
        int index = findMin(nums);
        System.out.println(index);
    }
}
