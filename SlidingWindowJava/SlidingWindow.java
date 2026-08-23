package SlidingWindowJava;

import java.util.*;

public class SlidingWindow {

    // 1. Maximum sum subarray of size K
    static void maximumSumSubarray(int[] arr, int k) {

        int windowSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {

            windowSum += arr[i];

            if (i >= k - 1) {

                maxSum = Math.max(maxSum, windowSum);

                windowSum -= arr[i - k + 1];
            }
        }

        System.out.println("1. Maximum Sum: " + maxSum);
    }


    // 2. Minimum sum subarray of size K
    static void minimumSumSubarray(int[] arr, int k) {

        int windowSum = 0;
        int minSum = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            windowSum += arr[i];

            if (i >= k - 1) {

                minSum = Math.min(minSum, windowSum);

                windowSum -= arr[i - k + 1];
            }
        }

        System.out.println("2. Minimum Sum: " + minSum);
    }


    // 3. Average of every subarray of size K
    static void averageOfSubarrays(int[] arr, int k) {

        int windowSum = 0;

        System.out.print("3. Averages: ");

        for (int i = 0; i < arr.length; i++) {

            windowSum += arr[i];

            if (i >= k - 1) {

                double average = (double) windowSum / k;

                System.out.print(average + " ");

                windowSum -= arr[i - k + 1];
            }
        }

        System.out.println();
    }


    // 4. Maximum number of consecutive 1s
    static void maximumConsecutiveOnes(int[] arr) {

        int current = 0;
        int maximum = 0;

        for (int num : arr) {

            if (num == 1) {
                current++;
                maximum = Math.max(maximum, current);
            } else {
                current = 0;
            }
        }

        System.out.println(
                "4. Maximum Consecutive 1s: " + maximum
        );
    }


    // 5. Longest subarray with sum <= K
    // Assumption: all numbers are non-negative
    static void longestSubarraySumAtMostK(int[] arr, int k) {

        int left = 0;
        int sum = 0;
        int maxLength = 0;

        for (int right = 0; right < arr.length; right++) {

            sum += arr[right];

            while (sum > k) {
                sum -= arr[left];
                left++;
            }

            int length = right - left + 1;

            maxLength = Math.max(maxLength, length);
        }

        System.out.println(
                "5. Longest Subarray Sum <= " + k
                        + ": " + maxLength
        );
    }


    // 6. Smallest subarray with sum >= K
    // Assumption: all numbers are positive
    static void smallestSubarraySumAtLeastK(int[] arr, int k) {

        int left = 0;
        int sum = 0;
        int minLength = Integer.MAX_VALUE;

        for (int right = 0; right < arr.length; right++) {

            sum += arr[right];

            while (sum >= k) {

                int length = right - left + 1;

                minLength = Math.min(minLength, length);

                sum -= arr[left];
                left++;
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            minLength = 0;
        }

        System.out.println(
                "6. Smallest Subarray Sum >= " + k
                        + ": " + minLength
        );
    }


    // 7. Longest substring without repeating characters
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

            int length = right - left + 1;

            if (length > maxLength) {

                maxLength = length;
                longest = str.substring(left, right + 1);
            }
        }

        System.out.println(
                "7. Longest Non-Repeating Substring: "
                        + longest
                        + " | Length: "
                        + maxLength
        );
    }


    // 8. Longest substring with at most K distinct characters
    static void longestSubstringKDistinct(String str, int k) {

        Map<Character, Integer> map = new HashMap<>();

        int left = 0;
        int maxLength = 0;
        String longest = "";

        for (int right = 0; right < str.length(); right++) {

            char ch = str.charAt(right);

            map.put(
                    ch,
                    map.getOrDefault(ch, 0) + 1
            );

            while (map.size() > k) {

                char leftChar = str.charAt(left);

                map.put(
                        leftChar,
                        map.get(leftChar) - 1
                );

                if (map.get(leftChar) == 0) {
                    map.remove(leftChar);
                }

                left++;
            }

            int length = right - left + 1;

            if (length > maxLength) {

                maxLength = length;
                longest = str.substring(left, right + 1);
            }
        }

        System.out.println(
                "8. Longest Substring At Most " + k
                        + " Distinct: "
                        + longest
                        + " | Length: "
                        + maxLength
        );
    }


    // 9. Maximum number of vowels in substring of size K
    static void maximumVowels(String str, int k) {

        int vowelCount = 0;
        int maxVowels = 0;

        for (int i = 0; i < str.length(); i++) {

            char ch = Character.toLowerCase(str.charAt(i));

            if (isVowel(ch)) {
                vowelCount++;
            }

            // Remove character leaving the window
            if (i >= k) {

                char oldChar =
                        Character.toLowerCase(str.charAt(i - k));

                if (isVowel(oldChar)) {
                    vowelCount--;
                }
            }

            if (i >= k - 1) {
                maxVowels = Math.max(maxVowels, vowelCount);
            }
        }

        System.out.println(
                "9. Maximum Vowels: " + maxVowels
        );
    }


    // Helper method
    static boolean isVowel(char ch) {

        return ch == 'a'
                || ch == 'e'
                || ch == 'i'
                || ch == 'o'
                || ch == 'u';
    }


    // 10. Minimum Window Substring
    static void minimumWindowSubstring(
            String str,
            String target) {

        Map<Character, Integer> required = new HashMap<>();

        // Count characters required
        for (char ch : target.toCharArray()) {

            required.put(
                    ch,
                    required.getOrDefault(ch, 0) + 1
            );
        }

        Map<Character, Integer> window = new HashMap<>();

        int left = 0;
        int formed = 0;

        int minLength = Integer.MAX_VALUE;
        int startIndex = 0;

        for (int right = 0; right < str.length(); right++) {

            char ch = str.charAt(right);

            window.put(
                    ch,
                    window.getOrDefault(ch, 0) + 1
            );

            if (required.containsKey(ch)
                    && window.get(ch).intValue()
                    == required.get(ch).intValue()) {

                formed++;
            }

            // Try to shrink the window
            while (formed == required.size()) {

                int length = right - left + 1;

                if (length < minLength) {

                    minLength = length;
                    startIndex = left;
                }

                char leftChar = str.charAt(left);

                window.put(
                        leftChar,
                        window.get(leftChar) - 1
                );

                if (required.containsKey(leftChar)
                        && window.get(leftChar)
                        < required.get(leftChar)) {

                    formed--;
                }

                left++;
            }
        }

        if (minLength == Integer.MAX_VALUE) {

            System.out.println(
                    "10. Minimum Window: Not Found"
            );

        } else {

            String result = str.substring(
                    startIndex,
                    startIndex + minLength
            );

            System.out.println(
                    "10. Minimum Window: " + result
            );
        }
    }


    public static void main(String[] args) {

        System.out.println(
                "========== SLIDING WINDOW ==========\n"
        );


        // 1. Maximum sum subarray of size K
        int[] arr1 = {2, 1, 5, 1, 3, 2};

        maximumSumSubarray(arr1, 3);


        // 2. Minimum sum subarray of size K
        int[] arr2 = {2, 1, 5, 1, 3, 2};

        minimumSumSubarray(arr2, 3);


        // 3. Average of every subarray of size K
        int[] arr3 = {
                1, 3, 2, 6, -1, 4, 1, 8, 2
        };

        averageOfSubarrays(arr3, 5);


        // 4. Maximum consecutive 1s
        int[] arr4 = {
                1, 1, 0, 1, 1, 1, 0, 1
        };

        maximumConsecutiveOnes(arr4);


        // 5. Longest subarray with sum <= K
        int[] arr5 = {
                1, 2, 1, 0, 1, 1, 0
        };

        longestSubarraySumAtMostK(arr5, 4);


        // 6. Smallest subarray with sum >= K
        int[] arr6 = {
                2, 1, 5, 2, 3, 2
        };

        smallestSubarraySumAtLeastK(arr6, 7);


        // 7. Longest substring without repeating
        String str1 = "abcabcbb";

        longestSubstringWithoutRepeating(str1);


        // 8. Longest substring with at most K distinct
        String str2 = "araaci";

        longestSubstringKDistinct(str2, 2);


        // 9. Maximum vowels in substring of size K
        String str3 = "abciiidef";

        maximumVowels(str3, 3);


        // 10. Minimum Window Substring
        String str4 = "ADOBECODEBANC";
        String target = "ABC";

        minimumWindowSubstring(str4, target);
    }
}
