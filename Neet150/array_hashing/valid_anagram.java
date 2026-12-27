package array_hashing;

import java.util.*;

public class valid_anagram {
  static HashMap<Character, Integer> HashMapCreation(String str) {
    HashMap<Character, Integer> hashmap = new HashMap<Character, Integer>();

    for (int i = 0; i < str.length(); i++) {
      char c = str.charAt(i);
      Integer count = hashmap.get(c); // Integer, not Character
      if (count == null) {
        hashmap.put(c, 1);
      } else {
        hashmap.put(c, count + 1);
      }
    }
    return hashmap;
  }

  public static void main(String[] args) {
    String s = "jar";
    String t = "jam";
    // String s = "racecar";
    // String t = "carrace";

    if (s.length() != t.length()) {
      System.out.println("False");
    }
    HashMap<Character, Integer> s_map = HashMapCreation(s);
    HashMap<Character, Integer> t_map = HashMapCreation(t);

    System.out.println(s_map);
    System.out.println(t_map);

    boolean isEqual = s_map.equals(t_map);
    System.out.println(isEqual); // true
  }
}