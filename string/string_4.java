package string;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class string_4 {

    //grouping anagrams in a string (Sorting/grouping)
     public static List<List<String>> groupAnagrams(String[] strs) {
    Map<String, List<String>> map = new HashMap<>();

    for (String word : strs) {
        char[] arr = word.toCharArray();
        Arrays.sort(arr);
        String key = new String(arr);

        map.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
    }

    return new ArrayList<>(map.values());
}


//aproch 2
public static List<List<String>> groupAnagramsOptimized(String[] strs) {
    Map<String, List<String>> map = new HashMap<>();

    for (String word : strs) {
        int[] freq = new int[26];

        for (char c : word.toCharArray()) {
            freq[c - 'a']++;
        }

        StringBuilder key = new StringBuilder();
        for (int f : freq) {
            key.append("#").append(f);
        }

        map.computeIfAbsent(key.toString(), k -> new ArrayList<>()).add(word);
    }

    return new ArrayList<>(map.values());
}
}
