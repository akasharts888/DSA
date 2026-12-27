package two_pointers;

import java.util.*;

public class three_sum {
    // static int[] twoSum(int[] nums, int target) {
    // HashMap<Integer, Integer> hashmap = new HashMap<>();
    // for (int i = 0; i < nums.length; i++) {
    // int diff = target - nums[i];
    // if (hashmap.containsKey(diff)) {
    // return new int[] { nums[i], diff };
    // }
    // hashmap.put(nums[i], i);
    // }
    // return new int[0];
    // };

    // static List<List<Integer>> threeSum(int[] nums) {
    // List<List<Integer>> result = new ArrayList<>();

    // for (int i = 0; i < nums.length; i++) {
    // int index = i;
    // int target = -nums[i];
    // int[] newArr = IntStream.range(0, nums.length).filter(j -> j != index).map(j
    // -> nums[j]).toArray();

    // // for (int num : newArr) {
    // // System.out.println(num);
    // // }
    // int values[] = twoSum(newArr, target);
    // if (values.length < 2) {
    // continue;
    // }
    // List<Integer> triplet = new ArrayList<>(List.of(nums[i], values[0],
    // values[1]));
    // Collections.sort(triplet);
    // if (!result.contains(triplet)) {
    // result.add(triplet);
    // }
    // System.out.printf("Index : %s, target : %s , First : %s and Second : %s%n",
    // i, nums[i], values[0], values[1]);

    // }
    // return result;
    // }
    static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            int l = i + 1;
            int r = nums.length - 1;

            while (l < r) {
                int sum = nums[i] + nums[l] + nums[r];
                if (sum > 0) {
                    r -= 1;
                } else if (sum < 0) {
                    l += 1;
                } else {
                    result.add(List.of(nums[i], nums[l], nums[r]));
                    while (l < r && nums[l] == nums[l + 1])
                        l++;
                    while (l < r && nums[r] == nums[r - 1])
                        r--;
                    l++;
                    r--;
                }
            }
        }

        return result;
    }

    public static void main(String args[]) {
        // int[] nums = { -1, 0, 1, 2, -1, -4, -2, -3, 3, 0, 4 };
        int[] nums = { -1, 0, 1, 2, -1, -4 };
        List<List<Integer>> result = threeSum(nums);
        System.out.println(result);
    }
}
