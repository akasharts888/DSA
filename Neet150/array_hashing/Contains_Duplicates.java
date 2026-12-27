package array_hashing;

import java.util.*;

public class Contains_Duplicates {
  static HashMap<Integer, Integer> HashMapCreation(int arr[]) {
    HashMap<Integer, Integer> hashmap = new HashMap<Integer, Integer>();

    for (int i = 0; i < arr.length; i++) {
      Integer n = hashmap.get(arr[i]);

      if (hashmap.get(arr[i]) == null) {
        hashmap.put(arr[i], 1);
      } else {
        hashmap.put(arr[i], ++n);
      }
    }

    return hashmap;
  }

  public static void main(String[] args) {
    int nums[] = { 1, 6, 5, 10, 6, 6, 10 };

    HashMap<Integer, Integer> hashmap = HashMapCreation(nums);

    for (Map.Entry<Integer, Integer> entry : hashmap.entrySet()) {

      if (entry.getValue() > 1) {
        System.out.println(entry.getKey());
      }
    }
  }
}