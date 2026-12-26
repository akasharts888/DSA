import java.util.*;

public class two_sum {

    static int[] twoSum(int[] nums, int target) {
        // int i = 0;
        // int j = nums.length;
        HashMap<Integer,Integer> hashmap = new HashMap<Integer,Integer>();
        for (int i = 0;i<nums.length;i++){
            hashmap.put(nums[i],i);
        }

        for ( int i = 0;i<nums.length;i++){
            int diff = target - nums[i];

            if ( hashmap.containsKey(diff) && hashmap.get(diff) != i){
                return new int[]{i, hashmap.get(diff)};
            }
        }
        return new int[0];
        // System.out.println(hashmap);
        // // while(i<j){
        // //     if(nums[i] + nums[j] != target)
        // // }

        // for ( int i = 0;i<nums.length;i++){
        //     for ( int j = nums.length-1;j>i;j--){
        //         if ( nums[i] + nums[j ] == target){
        //             result[0] = i;
        //             result[1] = j;
        //             return result;
        //         }
        //     }
        // }
        // return nums;
    };
    public static void main(String[] args) {
        int nums[] = {3,4,5,6};
        int target = 7;

        int values[] = twoSum(nums, target);

        System.out.printf("First : %s and Second : %s%n", values[0], values[1]);
    }
} 