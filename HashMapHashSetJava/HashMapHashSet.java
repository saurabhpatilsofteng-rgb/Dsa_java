package HashMapHashSetJava;

import java.util.*;

public class HashMapHashSet {

    // 1. Find duplicate elements
    static void findDuplicates(int[] arr) {

        Set<Integer> set = new HashSet<>();

        System.out.print("1. Duplicate Elements: ");

        for (int num : arr) {

            if (!set.add(num)) {
                System.out.print(num + " ");
            }
        }

        System.out.println();
    }


    // 2. Find frequency of elements
    static void findFrequency(int[] arr) {

        Map<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {

            map.put(
                    num,
                    map.getOrDefault(num, 0) + 1
            );
        }

        System.out.println(
                "2. Frequency: " + map
        );
    }


    // 3. Two Sum
    static void twoSum(int[] arr, int target) {

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {

            int complement = target - arr[i];

            if (map.containsKey(complement)) {

                System.out.println(
                        "3. Two Sum: "
                                + map.get(complement)
                                + " + "
                                + i
                                + " = "
                                + target
                );

                return;
            }

            map.put(arr[i], i);
        }

        System.out.println(
                "3. No Two Sum Pair Found"
        );
    }


    // 4. First non-repeating element
    static void firstNonRepeating(int[] arr) {

        Map<Integer, Integer> map =
                new LinkedHashMap<>();

        for (int num : arr) {

            map.put(
                    num,
                    map.getOrDefault(num, 0) + 1
            );
        }

        for (int num : arr) {

            if (map.get(num) == 1) {

                System.out.println(
                        "4. First Non-Repeating Element: "
                                + num
                );

                return;
            }
        }

        System.out.println(
                "4. No Non-Repeating Element"
        );
    }


    // 5. Intersection of two arrays
    static void intersection(
            int[] arr1,
            int[] arr2) {

        Set<Integer> set1 =
                new HashSet<>();

        Set<Integer> result =
                new LinkedHashSet<>();

        for (int num : arr1) {
            set1.add(num);
        }

        for (int num : arr2) {

            if (set1.contains(num)) {
                result.add(num);
            }
        }

        System.out.println(
                "5. Intersection: " + result
        );
    }


    // 6. Union of two arrays
    static void union(
            int[] arr1,
            int[] arr2) {

        Set<Integer> result =
                new LinkedHashSet<>();

        for (int num : arr1) {
            result.add(num);
        }

        for (int num : arr2) {
            result.add(num);
        }

        System.out.println(
                "6. Union: " + result
        );
    }


    // 7. Check whether two arrays contain same elements
    static void sameElements(
            int[] arr1,
            int[] arr2) {

        if (arr1.length != arr2.length) {

            System.out.println(
                    "7. Same Elements: false"
            );

            return;
        }

        Map<Integer, Integer> map =
                new HashMap<>();

        for (int num : arr1) {

            map.put(
                    num,
                    map.getOrDefault(num, 0) + 1
            );
        }

        for (int num : arr2) {

            if (!map.containsKey(num)) {

                System.out.println(
                        "7. Same Elements: false"
                );

                return;
            }

            map.put(
                    num,
                    map.get(num) - 1
            );

            if (map.get(num) == 0) {
                map.remove(num);
            }
        }

        System.out.println(
                "7. Same Elements: "
                        + map.isEmpty()
        );
    }


    // 8. Count subarrays with sum K
    static void countSubarraysWithSumK(
            int[] arr,
            int k) {

        Map<Integer, Integer> map =
                new HashMap<>();

        // Prefix sum 0 occurs once
        map.put(0, 1);

        int prefixSum = 0;
        int count = 0;

        for (int num : arr) {

            prefixSum += num;

            if (map.containsKey(prefixSum - k)) {

                count +=
                        map.get(prefixSum - k);
            }

            map.put(
                    prefixSum,
                    map.getOrDefault(
                            prefixSum,
                            0
                    ) + 1
            );
        }

        System.out.println(
                "8. Subarrays With Sum "
                        + k + ": " + count
        );
    }


    // 9. Longest consecutive sequence
    static void longestConsecutive(int[] arr) {

        Set<Integer> set =
                new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        int longest = 0;

        for (int num : set) {

            // Start of a sequence
            if (!set.contains(num - 1)) {

                int current = num;
                int length = 1;

                while (set.contains(current + 1)) {

                    current++;
                    length++;
                }

                longest =
                        Math.max(longest, length);
            }
        }

        System.out.println(
                "9. Longest Consecutive Sequence: "
                        + longest
        );
    }


    // 10. Group Anagrams
    static void groupAnagrams(
            String[] words) {

        Map<String, List<String>> map =
                new HashMap<>();

        for (String word : words) {

            char[] chars =
                    word.toCharArray();

            Arrays.sort(chars);

            String key =
                    new String(chars);

            map.computeIfAbsent(
                    key,
                    k -> new ArrayList<>()
            ).add(word);
        }

        System.out.println(
                "10. Group Anagrams:"
        );

        for (List<String> group :
                map.values()) {

            System.out.println(group);
        }
    }


    public static void main(String[] args) {

        System.out.println(
                "========== HASHMAP / HASHSET PROGRAMS ==========\n"
        );


        // 1. Find duplicate elements
        int[] arr1 = {
                10, 20, 30, 20, 40, 10, 50
        };

        findDuplicates(arr1);


        // 2. Find frequency
        int[] arr2 = {
                10, 20, 10, 30, 20, 10
        };

        findFrequency(arr2);


        // 3. Two Sum
        int[] arr3 = {
                2, 7, 11, 15
        };

        twoSum(arr3, 9);


        // 4. First non-repeating element
        int[] arr4 = {
                4, 5, 1, 2, 1, 4, 5
        };

        firstNonRepeating(arr4);


        // 5. Intersection
        int[] arr5 = {
                1, 2, 3, 4, 5
        };

        int[] arr6 = {
                3, 4, 5, 6, 7
        };

        intersection(arr5, arr6);


        // 6. Union
        union(arr5, arr6);


        // 7. Same elements
        int[] arr7 = {
                1, 2, 2, 3
        };

        int[] arr8 = {
                2, 3, 2, 1
        };

        sameElements(arr7, arr8);


        // 8. Count subarrays with sum K
        int[] arr9 = {
                1, 1, 1
        };

        countSubarraysWithSumK(arr9, 2);


        // 9. Longest consecutive sequence
        int[] arr10 = {
                100, 4, 200, 1, 3, 2
        };

        longestConsecutive(arr10);


        // 10. Group Anagrams
        String[] words = {
                "eat",
                "tea",
                "tan",
                "ate",
                "nat",
                "bat"
        };

        groupAnagrams(words);
    }
}