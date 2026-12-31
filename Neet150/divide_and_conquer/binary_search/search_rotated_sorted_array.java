package divide_and_conquer.binary_search;

public class search_rotated_sorted_array {
    private static int binarySearchTrace(int[] nums, int target, int si, int ei, int depth, String branch) {
        String pad = "  ".repeat(depth);
        if (si > ei) {
            System.out.printf("%s[%s] d=%d | range=[%d..%d] -> BASE CASE (not found, return -1)%n", pad, branch, depth,
                    si, ei);
            return -1;
        }
        int mid = si + (ei - si) / 2;
        System.out.printf(
                "%s[%s] d=%d | range=[%d..%d] | mid=%d (val=%d) | bounds=(si:%d, mid:%d, ei:%d) | target=%d%n",
                pad, branch, depth, si, ei, mid, nums[mid], nums[si], nums[mid], nums[ei], target);
        if (nums[mid] == target) {
            System.out.printf("%s -> FOUND at index %d%n", pad, mid);
            return mid;
        }
        int result;
        if (nums[si] <= nums[mid]) {
            if (nums[si] <= target && target < nums[mid]) {
                System.out.printf("%s  -> DIVIDE: Left sorted [%d..%d], target inside -> recurse LEFT [%d..%d]%n",
                        pad, nums[si], nums[mid], si, mid - 1);
                result = binarySearchTrace(nums, target, si, mid - 1, depth + 1, "LEFT-SORTED");
            } else {
                System.out.printf("%s  -> DIVIDE: Left sorted [%d..%d], target outside -> recurse RIGHT [%d..%d]%n",
                        pad, nums[si], nums[mid], mid + 1, ei);
                result = binarySearchTrace(nums, target, mid + 1, ei, depth + 1, "RIGHT-UNSORTED");
            }
        }
        if (nums[mid] < target && target <= nums[ei]) {
            System.out.printf("%s -> DIVIDE: Right sorted [%d..%d], target inside -> recurse RIGHT [%d..%d]%n", pad,
                    nums[mid], nums[ei], mid + 1, ei);
            result = binarySearchTrace(nums, target, mid + 1, ei, depth + 1, "RIGHT-SORTED");
        } else {
            System.out.printf("%s  -> DIVIDE: Right sorted [%d..%d], target outside -> recurse LEFT [%d..%d]%n",
                    pad, nums[mid], nums[ei], si, mid - 1);
            result = binarySearchTrace(nums, target, si, mid - 1, depth + 1, "LEFT-UNSORTED");
        }
        System.out.printf("%s <- CONQUER/RETURN from d=%d: %d%n", pad, depth, result);
        return result;
    }

    // return binarySearchTrace(nums, target, si, ei, 0, "ROOT");
    static int Binary_search(int nums[], int target, int si, int ei) {
        if (si > ei) {
            return -1;
        }

        int mid = si + (ei - si) / 2;
        if (nums[mid] == target) {
            return mid;
        }

        if (nums[si] <= nums[mid]) {
            if (nums[si] <= target && target < nums[mid]) {

                return Binary_search(nums, target, si, mid - 1);
            } else {
                return Binary_search(nums, target, mid + 1, ei);
            }
        }
        if (nums[mid] < target && target <= nums[ei]) {
            return Binary_search(nums, target, mid + 1, ei);
        } else {
            return Binary_search(nums, target, si, mid - 1);
        }
    }

    static int search(int[] nums, int target) {
        return Binary_search(nums, target, 0, nums.length - 1);
    }

    public static void main(String args[]) {
        int nums[] = { 3, 4, 5, 6, 1, 2 };
        int target = 1;
        int index = search(nums, target);
        System.out.println(index);
    }
}
