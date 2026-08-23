package PrefixSumJava;

import java.util.*;

public class PrefixSum {

    // 1. Find prefix sum of an array
    static void prefixSum(int[] arr) {

        int[] prefix = new int[arr.length];

        prefix[0] = arr[0];

        for (int i = 1; i < arr.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        System.out.println("1. Prefix Sum: "
                + Arrays.toString(prefix));
    }


    // 2. Find sum of elements between two indexes
    static void rangeSum(int[] arr, int left, int right) {

        int sum = 0;

        for (int i = left; i <= right; i++) {
            sum += arr[i];
        }

        System.out.println(
                "2. Sum from index " + left
                        + " to " + right
                        + ": " + sum
        );
    }


    // 3. Find equilibrium index
    static void equilibriumIndex(int[] arr) {

        int totalSum = 0;

        for (int num : arr) {
            totalSum += num;
        }

        int leftSum = 0;

        for (int i = 0; i < arr.length; i++) {

            int rightSum = totalSum
                    - leftSum
                    - arr[i];

            if (leftSum == rightSum) {

                System.out.println(
                        "3. Equilibrium Index: " + i
                );

                return;
            }

            leftSum += arr[i];
        }

        System.out.println(
                "3. No Equilibrium Index"
        );
    }


    // 4. Find subarray with a given sum
    // Assumes positive numbers
    static void subarrayWithGivenSum(
            int[] arr, int target) {

        int left = 0;
        int sum = 0;

        for (int right = 0; right < arr.length; right++) {

            sum += arr[right];

            while (sum > target && left <= right) {

                sum -= arr[left];
                left++;
            }

            if (sum == target) {

                System.out.println(
                        "4. Subarray With Sum " + target
                        + ": Index "
                        + left + " to " + right
                );

                return;
            }
        }

        System.out.println(
                "4. No Subarray Found"
        );
    }


    // 5. Count subarrays with sum equal to K
    // Works with positive, negative and zero values
    static void countSubarraysWithSumK(
            int[] arr, int k) {

        Map<Integer, Integer> map =
                new HashMap<>();

        map.put(0, 1);

        int prefixSum = 0;
        int count = 0;

        for (int num : arr) {

            prefixSum += num;

            if (map.containsKey(prefixSum - k)) {

                count += map.get(prefixSum - k);
            }

            map.put(
                    prefixSum,
                    map.getOrDefault(prefixSum, 0) + 1
            );
        }

        System.out.println(
                "5. Number of Subarrays With Sum "
                        + k + ": " + count
        );
    }


    // 6. Find longest subarray with sum K
    // Works with positive, negative and zero values
    static void longestSubarrayWithSumK(
            int[] arr, int k) {

        Map<Integer, Integer> map =
                new HashMap<>();

        int prefixSum = 0;
        int maxLength = 0;

        for (int i = 0; i < arr.length; i++) {

            prefixSum += arr[i];

            // If prefix sum itself is K
            if (prefixSum == k) {
                maxLength = i + 1;
            }

            // Store first occurrence only
            if (!map.containsKey(prefixSum)) {
                map.put(prefixSum, i);
            }

            if (map.containsKey(prefixSum - k)) {

                int length =
                        i - map.get(prefixSum - k);

                maxLength =
                        Math.max(maxLength, length);
            }
        }

        System.out.println(
                "6. Longest Subarray With Sum "
                        + k + ": " + maxLength
        );
    }


    // 7. Maximum subarray sum using prefix sum
    static void maximumSubarrayUsingPrefixSum(
            int[] arr) {

        int prefixSum = 0;
        int minimumPrefix = 0;

        int maxSum = Integer.MIN_VALUE;

        for (int num : arr) {

            prefixSum += num;

            maxSum = Math.max(
                    maxSum,
                    prefixSum - minimumPrefix
            );

            minimumPrefix =
                    Math.min(
                            minimumPrefix,
                            prefixSum
                    );
        }

        System.out.println(
                "7. Maximum Subarray Sum: "
                        + maxSum
        );
    }


    // 8. Range sum queries
    static void rangeSumQueries(
            int[] arr,
            int[][] queries) {

        int[] prefix =
                new int[arr.length];

        prefix[0] = arr[0];

        for (int i = 1; i < arr.length; i++) {
            prefix[i] =
                    prefix[i - 1] + arr[i];
        }

        System.out.println("8. Range Sum Queries:");

        for (int[] query : queries) {

            int left = query[0];
            int right = query[1];

            int sum;

            if (left == 0) {
                sum = prefix[right];
            } else {
                sum =
                        prefix[right]
                        - prefix[left - 1];
            }

            System.out.println(
                    "   [" + left + ", " + right
                    + "] = " + sum
            );
        }
    }


    // 9. Find pivot index
    static void pivotIndex(int[] arr) {

        int totalSum = 0;

        for (int num : arr) {
            totalSum += num;
        }

        int leftSum = 0;

        for (int i = 0; i < arr.length; i++) {

            int rightSum =
                    totalSum
                    - leftSum
                    - arr[i];

            if (leftSum == rightSum) {

                System.out.println(
                        "9. Pivot Index: " + i
                );

                return;
            }

            leftSum += arr[i];
        }

        System.out.println(
                "9. No Pivot Index"
        );
    }


    // 10. Number of subarrays with equal 0s and 1s
    static void equalZeroesAndOnes(int[] arr) {

        /*
         * Convert:
         *
         * 0 -> -1
         * 1 -> +1
         *
         * If prefix sum repeats,
         * the subarray between those
         * positions has equal 0s and 1s.
         */

        Map<Integer, Integer> map =
                new HashMap<>();

        map.put(0, 1);

        int prefixSum = 0;
        int count = 0;

        for (int num : arr) {

            if (num == 0) {
                prefixSum--;
            } else {
                prefixSum++;
            }

            if (map.containsKey(prefixSum)) {

                count += map.get(prefixSum);
            }

            map.put(
                    prefixSum,
                    map.getOrDefault(prefixSum, 0) + 1
            );
        }

        System.out.println(
                "10. Subarrays With Equal 0s and 1s: "
                        + count
        );
    }


    public static void main(String[] args) {

        System.out.println(
                "========== PREFIX SUM PROGRAMS ==========\n"
        );


        // 1. Prefix Sum
        int[] arr1 = {
                1, 2, 3, 4, 5
        };

        prefixSum(arr1);


        // 2. Sum between two indexes
        int[] arr2 = {
                10, 20, 30, 40, 50
        };

        rangeSum(arr2, 1, 3);


        // 3. Equilibrium Index
        int[] arr3 = {
                1, 3, 5, 2, 2
        };

        equilibriumIndex(arr3);


        // 4. Subarray with given sum
        int[] arr4 = {
                1, 2, 3, 7, 5
        };

        subarrayWithGivenSum(arr4, 12);


        // 5. Count subarrays with sum K
        int[] arr5 = {
                1, 1, 1
        };

        countSubarraysWithSumK(arr5, 2);


        // 6. Longest subarray with sum K
        int[] arr6 = {
                10, 5, 2, 7, 1, 9
        };

        longestSubarrayWithSumK(arr6, 15);


        // 7. Maximum subarray sum using prefix sum
        int[] arr7 = {
                -2, 1, -3, 4, -1, 2, 1, -5, 4
        };

        maximumSubarrayUsingPrefixSum(arr7);


        // 8. Range Sum Queries
        int[] arr8 = {
                1, 2, 3, 4, 5
        };

        int[][] queries = {
                {0, 2},
                {1, 3},
                {2, 4}
        };

        rangeSumQueries(arr8, queries);


        // 9. Pivot Index
        int[] arr9 = {
                1, 7, 3, 6, 5, 6
        };

        pivotIndex(arr9);


        // 10. Equal 0s and 1s
        int[] arr10 = {
                0, 0, 1, 0, 0, 0, 1, 1
        };

        equalZeroesAndOnes(arr10);
    }
}
