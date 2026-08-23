package TwoPointerJava;

import java.util.*;

public class TwoPointer {

    // 1. Reverse an array using two pointers
    static void reverseArray(int[] arr) {

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        System.out.println("1. Reversed Array: "
                + Arrays.toString(arr));
    }


    // 2. Check whether an array is a palindrome
    static void checkPalindrome(int[] arr) {

        int left = 0;
        int right = arr.length - 1;

        boolean isPalindrome = true;

        while (left < right) {

            if (arr[left] != arr[right]) {
                isPalindrome = false;
                break;
            }

            left++;
            right--;
        }

        System.out.println("2. Array Palindrome: "
                + isPalindrome);
    }


    // 3. Two Sum in a sorted array
    static void twoSumSorted(int[] arr, int target) {

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            int sum = arr[left] + arr[right];

            if (sum == target) {

                System.out.println(
                        "3. Two Sum: "
                        + arr[left] + " + "
                        + arr[right] + " = "
                        + target
                );

                return;
            }

            else if (sum < target) {
                left++;
            }

            else {
                right--;
            }
        }

        System.out.println("3. No pair found");
    }


    // 4. Remove duplicates from a sorted array
    static void removeDuplicates(int[] arr) {

        int j = 0;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] != arr[j]) {

                j++;
                arr[j] = arr[i];
            }
        }

        System.out.print("4. After Removing Duplicates: ");

        for (int i = 0; i <= j; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }


    // 5. Move zeroes to the end
    static void moveZeroes(int[] arr) {

        int left = 0;

        for (int right = 0; right < arr.length; right++) {

            if (arr[right] != 0) {

                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
            }
        }

        System.out.println("5. Zeroes Moved To End: "
                + Arrays.toString(arr));
    }


    // 6. Find a pair with a given sum
    // Works for an unsorted array by sorting first
    static void pairWithGivenSum(int[] arr, int target) {

        Arrays.sort(arr);

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            int sum = arr[left] + arr[right];

            if (sum == target) {

                System.out.println(
                        "6. Pair With Given Sum: "
                        + arr[left] + " + "
                        + arr[right] + " = "
                        + target
                );

                return;
            }

            else if (sum < target) {
                left++;
            }

            else {
                right--;
            }
        }

        System.out.println("6. No pair found");
    }


    // 7. Find a pair with a given difference
    static void pairWithGivenDifference(int[] arr, int difference) {

        Arrays.sort(arr);

        int left = 0;
        int right = 1;

        while (right < arr.length) {

            int diff = arr[right] - arr[left];

            if (diff == difference) {

                System.out.println(
                        "7. Pair With Given Difference: "
                        + arr[right] + " - "
                        + arr[left] + " = "
                        + difference
                );

                return;
            }

            else if (diff < difference) {
                right++;
            }

            else {
                left++;

                if (left == right) {
                    right++;
                }
            }
        }

        System.out.println("7. No pair found");
    }


    // 8. Merge two sorted arrays
    static void mergeSortedArrays(int[] arr1, int[] arr2) {

        int[] result =
                new int[arr1.length + arr2.length];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < arr1.length &&
               j < arr2.length) {

            if (arr1[i] <= arr2[j]) {

                result[k] = arr1[i];
                i++;
            }

            else {

                result[k] = arr2[j];
                j++;
            }

            k++;
        }

        while (i < arr1.length) {

            result[k] = arr1[i];
            i++;
            k++;
        }

        while (j < arr2.length) {

            result[k] = arr2[j];
            j++;
            k++;
        }

        System.out.println(
                "8. Merged Array: "
                + Arrays.toString(result)
        );
    }


    // 9. Container With Most Water
    static void containerWithMostWater(int[] height) {

        int left = 0;
        int right = height.length - 1;

        int maxArea = 0;

        while (left < right) {

            int width = right - left;

            int minHeight =
                    Math.min(height[left], height[right]);

            int area = width * minHeight;

            maxArea = Math.max(maxArea, area);

            if (height[left] < height[right]) {
                left++;
            }
            else {
                right--;
            }
        }

        System.out.println(
                "9. Maximum Water: " + maxArea
        );
    }


    // 10. Three Sum
    static void threeSum(int[] arr, int target) {

        Arrays.sort(arr);

        System.out.println("10. Three Sum:");

        boolean found = false;

        for (int i = 0; i < arr.length - 2; i++) {

            int left = i + 1;
            int right = arr.length - 1;

            while (left < right) {

                int sum =
                        arr[i] + arr[left] + arr[right];

                if (sum == target) {

                    System.out.println(
                            arr[i] + " + "
                            + arr[left] + " + "
                            + arr[right] + " = "
                            + target
                    );

                    found = true;

                    left++;
                    right--;
                }

                else if (sum < target) {
                    left++;
                }

                else {
                    right--;
                }
            }
        }

        if (!found) {
            System.out.println("No triplet found");
        }
    }


    public static void main(String[] args) {

        System.out.println("========== TWO POINTER PROGRAMS ==========\n");


        // 1. Reverse Array
        int[] arr1 = {10, 20, 30, 40, 50};

        reverseArray(arr1);


        // 2. Array Palindrome
        int[] arr2 = {1, 2, 3, 2, 1};

        checkPalindrome(arr2);


        // 3. Two Sum in Sorted Array
        int[] arr3 = {1, 2, 3, 4, 6, 8, 10};

        twoSumSorted(arr3, 10);


        // 4. Remove Duplicates
        int[] arr4 = {1, 1, 2, 2, 3, 3, 4, 5};

        removeDuplicates(arr4);


        // 5. Move Zeroes
        int[] arr5 = {0, 1, 0, 3, 12};

        moveZeroes(arr5);


        // 6. Pair With Given Sum
        int[] arr6 = {10, 5, 20, 3, 7};

        pairWithGivenSum(arr6, 10);


        // 7. Pair With Given Difference
        int[] arr7 = {10, 5, 20, 3, 7};

        pairWithGivenDifference(arr7, 5);


        // 8. Merge Two Sorted Arrays
        int[] arr8 = {1, 3, 5, 7};
        int[] arr9 = {2, 4, 6, 8};

        mergeSortedArrays(arr8, arr9);


        // 9. Container With Most Water
        int[] height = {
                1, 8, 6, 2, 5, 4, 8, 3, 7
        };

        containerWithMostWater(height);


        // 10. Three Sum
        int[] arr10 = {
                -1, 0, 1, 2, -1, -4
        };

        threeSum(arr10, 0);
    }
}