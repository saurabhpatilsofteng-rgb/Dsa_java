package StringJava;

import java.util.*;

public class string {

    // 1. Reverse a string
    static void reverseString(String str) {

        String reversed = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reversed = reversed + str.charAt(i);
        }

        System.out.println("1. Reversed String: " + reversed);
    }

    // 2. Check whether a string is palindrome
    static void checkPalindrome(String str) {

        String reversed = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reversed = reversed + str.charAt(i);
        }

        if (str.equals(reversed)) {
            System.out.println("2. Palindrome: Yes");
        } else {
            System.out.println("2. Palindrome: No");
        }
    }

    // 3. Count frequency of each character
    static void characterFrequency(String str) {

        Map<Character, Integer> map = new LinkedHashMap<>();

        for (char ch : str.toCharArray()) {

            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        System.out.println("3. Character Frequency: " + map);
    }

    // 4. Find first non-repeating character
    static void firstNonRepeatingCharacter(String str) {

        Map<Character, Integer> map = new LinkedHashMap<>();

        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (char ch : str.toCharArray()) {

            if (map.get(ch) == 1) {
                System.out.println(
                        "4. First Non-Repeating Character: " + ch
                );
                return;
            }
        }

        System.out.println("4. No non-repeating character found");
    }

    // 5. Find duplicate characters
    static void duplicateCharacters(String str) {

        Map<Character, Integer> map = new LinkedHashMap<>();

        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        System.out.print("5. Duplicate Characters: ");

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {

            if (entry.getValue() > 1) {
                System.out.print(entry.getKey() + " ");
            }
        }

        System.out.println();
    }

    // 6. Check whether two strings are anagrams
    static void checkAnagram(String str1, String str2) {

        if (str1.length() != str2.length()) {
            System.out.println("6. Anagram: No");
            return;
        }

        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        if (Arrays.equals(arr1, arr2)) {
            System.out.println("6. Anagram: Yes");
        } else {
            System.out.println("6. Anagram: No");
        }
    }

    // 7. Remove duplicate characters
    static void removeDuplicateCharacters(String str) {

        Set<Character> set = new LinkedHashSet<>();

        for (char ch : str.toCharArray()) {
            set.add(ch);
        }

        String result = "";

        for (char ch : set) {
            result = result + ch;
        }

        System.out.println(
                "7. After Removing Duplicates: " + result
        );
    }

    // 8. Longest substring without repeating characters
    static void longestSubstringWithoutRepeating(String str) {

        Set<Character> set = new HashSet<>();

        int left = 0;
        int maxLength = 0;
        String longest = "";

        for (int right = 0; right < str.length(); right++) {

            char ch = str.charAt(right);

            while (set.contains(ch)) {
                set.remove(str.charAt(left));
                left++;
            }

            set.add(ch);

            int currentLength = right - left + 1;

            if (currentLength > maxLength) {
                maxLength = currentLength;
                longest = str.substring(left, right + 1);
            }
        }

        System.out.println(
                "8. Longest Substring Without Repeating: "
                        + longest
                        + " (Length: "
                        + maxLength
                        + ")"
        );
    }

    // 9. Count vowels and consonants
    static void countVowelsAndConsonants(String str) {

        int vowels = 0;
        int consonants = 0;

        str = str.toLowerCase();

        for (char ch : str.toCharArray()) {

            if (ch >= 'a' && ch <= 'z') {

                if (ch == 'a' ||
                    ch == 'e' ||
                    ch == 'i' ||
                    ch == 'o' ||
                    ch == 'u') {

                    vowels++;
                }
                else {
                    consonants++;
                }
            }
        }

        System.out.println("9. Vowels: " + vowels);
        System.out.println("   Consonants: " + consonants);
    }

    // 10. Find longest palindromic substring
    static void longestPalindromicSubstring(String str) {

        if (str == null || str.length() == 0) {
            return;
        }

        String longest = "";

        for (int i = 0; i < str.length(); i++) {

            // Odd length palindrome
            String odd = expandFromCenter(str, i, i);

            // Even length palindrome
            String even = expandFromCenter(str, i, i + 1);

            if (odd.length() > longest.length()) {
                longest = odd;
            }

            if (even.length() > longest.length()) {
                longest = even;
            }
        }

        System.out.println(
                "10. Longest Palindromic Substring: " + longest
        );
    }

    // Helper method for longest palindromic substring
    static String expandFromCenter(String str, int left, int right) {

        while (left >= 0 &&
               right < str.length() &&
               str.charAt(left) == str.charAt(right)) {

            left--;
            right++;
        }

        return str.substring(left + 1, right);
    }


    public static void main(String[] args) {

        String str = "programming";

        String palindrome = "madam";

        String anagram1 = "listen";
        String anagram2 = "silent";

        String longestSubstring = "abcabcbb";

        String vowelString = "Hello World";

        String longestPalindrome = "babad";


        System.out.println("========== STRING PROGRAMS ==========\n");

        // 1
        reverseString(str);

        // 2
        checkPalindrome(palindrome);

        // 3
        characterFrequency(str);

        // 4
        firstNonRepeatingCharacter(str);

        // 5
        duplicateCharacters(str);

        // 6
        checkAnagram(anagram1, anagram2);

        // 7
        removeDuplicateCharacters(str);

        // 8
        longestSubstringWithoutRepeating(longestSubstring);

        // 9
        countVowelsAndConsonants(vowelString);

        // 10
        longestPalindromicSubstring(longestPalindrome);
    }
}