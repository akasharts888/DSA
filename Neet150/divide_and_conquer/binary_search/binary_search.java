package divide_and_conquer.binary_search;

import java.util.*;

public class binary_search {
    static int BinarySearch(int nums[], int target) {
        int l = 0;
        int r = nums.length - 1;

        while (l <= r) {
            int mid = l + (r - l) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        return -1;
    }

    static int BinarySearchR(int nums[], int target, int si, int ei) {
        if (si > ei) {
            return -1;
        }
        int mid = si + (ei - si) / 2;
        if (nums[mid] == target) {
            return mid;
        }
        if (nums[mid] < target) {
            return BinarySearchR(nums, target, mid + 1, ei);
        } else {
            return BinarySearchR(nums, target, si, mid - 1);
        }
    }

    public static void main(String args[]) {
        int nums[] = { 2, 5, 8, 12, 16, 23, 38, 56, 72, 91 };
        int target = 23;
        int index = BinarySearch(nums, target);
        int indexR = BinarySearchR(nums, target, 0, nums.length - 1);
        System.out.println(index);
        System.out.println(indexR);
    }
}
