package string;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class string_3 {


    //Find Anagram Indices in String
    public static List<Integer> findAnagrams(String s, String p) {
    List<Integer> result = new ArrayList<>();

    if (s.length() < p.length()) return result;

    int[] pFreq = new int[26];
    int[] sFreq = new int[26];

    for (char c : p.toCharArray()) {
        pFreq[c - 'a']++;
    }

    int window = p.length();

    for (int i = 0; i < s.length(); i++) {
        sFreq[s.charAt(i) - 'a']++;

        if (i >= window) {
            sFreq[s.charAt(i - window) - 'a']--;
        }

        if (Arrays.equals(pFreq, sFreq)) {
            result.add(i - window + 1);
        }
    }

    return result;
}


//Longest Substring Without Repeating Characters

public static int lengthOfLongestSubstring(String s) {
    Set<Character> set = new HashSet<>();
    int left = 0, maxLen = 0;

    for (int right = 0; right < s.length(); right++) {
        while (set.contains(s.charAt(right))) {
            set.remove(s.charAt(left));
            left++;
        }

        set.add(s.charAt(right));
        maxLen = Math.max(maxLen, right - left + 1);
    }

    return maxLen;
}


//Minimum Window Substring means find smallest substring containing all characters of another string
public static String minWindow(String s, String t) {
    if (s.length() < t.length()) return "";

    int[] freq = new int[128];

    for (char c : t.toCharArray()) {
        freq[c]++;
    }

    int left = 0, right = 0;
    int count = t.length();
    int minLen = Integer.MAX_VALUE;
    int start = 0;

    while (right < s.length()) {
        if (freq[s.charAt(right++)]-- > 0) {
            count--;
        }

        while (count == 0) {
            if (right - left < minLen) {
                minLen = right - left;
                start = left;
            }

            if (freq[s.charAt(left++)]++ == 0) {
                count++;
            }
        }
    }

    return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
}


//Shortest Subarray / Window Contains All Words

public static String shortestWindow(String[] arr, String[] target) {
    Map<String, Integer> need = new HashMap<>();
    for (String w : target) {
        need.put(w, need.getOrDefault(w, 0) + 1);
    }

    int required = need.size();
    int formed = 0;

    Map<String, Integer> window = new HashMap<>();

    int left = 0, right = 0;
    int minLen = Integer.MAX_VALUE;
    int start = 0;

    while (right < arr.length) {
        String word = arr[right];
        window.put(word, window.getOrDefault(word, 0) + 1);

        if (need.containsKey(word) &&
            window.get(word).intValue() == need.get(word).intValue()) {
            formed++;
        }

        while (formed == required) {
            if (right - left + 1 < minLen) {
                minLen = right - left + 1;
                start = left;
            }

            String leftWord = arr[left];
            window.put(leftWord, window.get(leftWord) - 1);

            if (need.containsKey(leftWord) &&
                window.get(leftWord) < need.get(leftWord)) {
                formed--;
            }

            left++;
        }

        right++;
    }

    return minLen == Integer.MAX_VALUE ? "" : Arrays.toString(Arrays.copyOfRange(arr, start, start + minLen));
}
    
}
