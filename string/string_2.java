package string;

public class string_2 {

    //First Unique Character in String
    public static int firstUniqueChar(String s) {
    int[] freq = new int[26];

    for (char c : s.toCharArray()) {
        freq[c - 'a']++;
    }

    for (int i = 0; i < s.length(); i++) {
        if (freq[s.charAt(i) - 'a'] == 1) {
            return i;
        }
    }

    return -1;
}

//Ransom Note means a string can be constructed from another string
public static boolean canConstruct(String ransomNote, String magazine) {
    int[] freq = new int[26];

    for (char c : magazine.toCharArray()) {
        freq[c - 'a']++;
    }

    for (char c : ransomNote.toCharArray()) {
        if (--freq[c - 'a'] < 0) {
            return false;
        }
    }

    return true;
}



//Valid Anagram means two strings are anagram 
//anagram means two strings have same characters but in different order
public static boolean isAnagram(String s, String t) {
    if (s.length() != t.length()) return false;

    int[] freq = new int[26];

    for (char c : s.toCharArray()) {
        freq[c - 'a']++;
    }

    for (char c : t.toCharArray()) {
        freq[c - 'a']--;
    }

    for (int f : freq) {
        if (f != 0) return false;
    }

    return true;
}

    
}
