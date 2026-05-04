package string;

import java.util.HashMap;
import java.util.Map;

public class string_5 {

    // Is Isomorphic String means two strings are isomorphic means they have same character mapping but different order
    public static boolean isIsomorphic(String s, String t) {
    if (s.length() != t.length()) return false;

    Map<Character, Character> mapST = new HashMap<>();
    Map<Character, Character> mapTS = new HashMap<>();

    for (int i = 0; i < s.length(); i++) {
        char c1 = s.charAt(i);
        char c2 = t.charAt(i);

        if (mapST.containsKey(c1) && mapST.get(c1) != c2) return false;
        if (mapTS.containsKey(c2) && mapTS.get(c2) != c1) return false;

        mapST.put(c1, c2);
        mapTS.put(c2, c1);
    }

    return true;
}


//Is Palindrome
public static boolean isPalindrome(String s) {
    int left = 0, right = s.length() - 1;

    while (left < right) {
        if (s.charAt(left) != s.charAt(right)) {
            return false;
        }
        left++;
        right--;
    }

    return true;
}

//Extended Version

public static boolean isPalindromeClean(String s) {
    int l = 0, r = s.length() - 1;

    while (l < r) {
        while (l < r && !Character.isLetterOrDigit(s.charAt(l))) l++;
        while (l < r && !Character.isLetterOrDigit(s.charAt(r))) r--;

        if (Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) {
            return false;
        }

        l++;
        r--;
    }

    return true;
}

//Longest Palindromic Substring
public static String longestPalindrome(String s) {
    if (s == null || s.length() < 1) return "";

    int start = 0, end = 0;

    for (int i = 0; i < s.length(); i++) {
        int len1 = expand(s, i, i);       // odd
        int len2 = expand(s, i, i + 1);   // even

        int len = Math.max(len1, len2);

        if (len > end - start) {
            start = i - (len - 1) / 2;
            end = i + len / 2;
        }
    }

    return s.substring(start, end + 1);
}

private static int expand(String s, int left, int right) {
    while (left >= 0 && right < s.length()
            && s.charAt(left) == s.charAt(right)) {
        left--;
        right++;
    }
    return right - left - 1;
}
    
}
