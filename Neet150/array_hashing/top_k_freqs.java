package array_hashing;

import java.util.*;

public class top_k_freqs {
    static int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> countMap = new HashMap<>();

        for (int num : nums) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }
        // System.err.println(countMap);
        List<Map.Entry<Integer, Integer>> entries = new ArrayList<>(countMap.entrySet());
        entries.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = entries.get(i).getKey();
        }
        return result;
    }

    public static void main(String args[]) {
        int nums[] = { 7, 8, 9, 9, 10, 12, 0, 2, 3, 1, 2, 2, 3, 3, 3 };
        int k = 2;
        int[] results = topKFrequent(nums, k);
        for (int i = 0; i < results.length; i++) {
            System.err.println(results[i]);
        }
    }
}
