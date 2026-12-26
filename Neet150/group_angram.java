import java.util.*;

public class group_angram{
    // static HashMap<Character, Integer> HashMapCreation(String str){
    //     HashMap<Character,Integer> hashmap = new HashMap<Character,Integer>();

    //     for (int i = 0;i<str.length();i++){
    //         char c = str.charAt(i);
    //         Integer count = hashmap.get(c); // Integer, not Character
    //         if (count == null) {
    //             hashmap.put(c, 1);
    //         } else {
    //             hashmap.put(c, count + 1);
    //         }
    //     }
    //     return hashmap;
    // }
    static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> res = new HashMap<>();

        for (String s : strs) {
            char[] charArray = s.toCharArray();
            Arrays.sort(charArray);
            String sortedS = new String(charArray);
            res.putIfAbsent(sortedS, new ArrayList<>());
            res.get(sortedS).add(s);
        }
        return new ArrayList<>(res.values());
    }
    // static List<List<String>> groupAnagrams(String[] strs) {
    //     List<Map<Character, Integer>> hashs = new ArrayList<>();
    //     List<List<String>> result = new ArrayList<>();
    //     for (int i = 0;i<strs.length;i++){
    //         hashs.add(HashMapCreation(strs[i]));
    //     }
    //     // Track words that have already been added to a group
    //     boolean[] visited = new boolean[strs.length];

    //     for (int i = 0;i<hashs.size();i++){
    //         if (visited[i]) {
    //             continue; // Skip if this word is already in a group
    //         }
    //         List<String> currentGroup = new ArrayList<>();
    //         currentGroup.add(strs[i]);
    //         visited[i] = true;
            
    //         for (int j = i+1;j<hashs.size();j++){
    //             if (!visited[j] && hashs.get(i).equals(hashs.get(j))) {
    //                 currentGroup.add(strs[j]);
    //                 visited[j] = true;
    //             }
    //         }
    //         result.add(currentGroup);
    //     }

    //     return result;
    // }
    
    
    public static void main(String args[]){
        String strs[] = {"act","pots","tops","cat","stop","hat"};
        List<List<String>> result = groupAnagrams(strs);
        System.out.println(result);
    }
}