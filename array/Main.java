import java.util.*;

public class Main {

    // 1. Find largest and smallest element
    static void findLargestSmallest(int[] arr) {

        int largest = arr[0];
        int smallest = arr[0];

        for (int num : arr) {

            if (num > largest) {
                largest = num;
            }

            if (num < smallest) {
                smallest = num;
            }
        }

        System.out.println("1. Largest: " + largest);
        System.out.println("   Smallest: " + smallest);
    }

    // 2. Find second-largest element
    static void findSecondLargest(int[] arr) {

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num : arr) {

            if (num > largest) {
                secondLargest = largest;
                largest = num;
            }
            else if (num > secondLargest && num != largest) {
                secondLargest = num;
            }
        }

        System.out.println("2. Second Largest: " + secondLargest);
    }

    // 3. Reverse an array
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

        System.out.println("3. Reversed Array: "
                + Arrays.toString(arr));
    }

    // 4. Remove duplicates from sorted array
    static void removeDuplicates(int[] arr) {

        int j = 0;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] != arr[j]) {
                j++;
                arr[j] = arr[i];
            }
        }

        System.out.print("4. Array after removing duplicates: ");

        for (int i = 0; i <= j; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

    // 5. Find missing number from 1 to n
    static void findMissingNumber(int[] arr, int n) {

        int expectedSum = n * (n + 1) / 2;

        int actualSum = 0;

        for (int num : arr) {
            actualSum += num;
        }

        int missing = expectedSum - actualSum;

        System.out.println("5. Missing Number: " + missing);
    }

    // 6. Find duplicate elements
    static void findDuplicates(int[] arr) {

        System.out.print("6. Duplicate Elements: ");

        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] == arr[j]) {

                    System.out.print(arr[i] + " ");
                    break;
                }
            }
        }

        System.out.println();
    }

    // 7. Maximum subarray sum - Kadane's Algorithm
    static void kadaneAlgorithm(int[] arr) {

        int currentSum = arr[0];
        int maxSum = arr[0];

        for (int i = 1; i < arr.length; i++) {

            currentSum = Math.max(arr[i],
                    currentSum + arr[i]);

            maxSum = Math.max(maxSum, currentSum);
        }

        System.out.println("7. Maximum Subarray Sum: " + maxSum);
    }

    // 8. Move all zeroes to the end
    static void moveZeroes(int[] arr) {

        int index = 0;

        for (int num : arr) {

            if (num != 0) {
                arr[index] = num;
                index++;
            }
        }

        while (index < arr.length) {
            arr[index] = 0;
            index++;
        }

        System.out.println("8. Zeroes moved to end: "
                + Arrays.toString(arr));
    }

    // 9. Two Sum
    static void twoSum(int[] arr, int target) {

        System.out.print("9. Two Sum: ");

        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] + arr[j] == target) {

                    System.out.println(
                            arr[i] + " + " + arr[j]
                            + " = " + target
                    );

                    return;
                }
            }
        }

        System.out.println("No pair found");
    }

    // 10. Merge two sorted arrays
    static void mergeSortedArrays(int[] arr1, int[] arr2) {

        int[] result = new int[arr1.length + arr2.length];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < arr1.length && j < arr2.length) {

            if (arr1[i] < arr2[j]) {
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

        System.out.println("10. Merged Array: "
                + Arrays.toString(result));
    }


    public static void main(String[] args) {

        // 1
        int[] arr1 = {10, 5, 20, 8, 15};

        // 2
        int[] arr2 = {10, 5, 20, 8, 15};

        // 3
        int[] arr3 = {10, 20, 30, 40, 50};

        // 4
        int[] arr4 = {1, 1, 2, 2, 3, 3, 4, 5, 5};

        // 5
        int[] arr5 = {1, 2, 3, 5, 6};

        // 6
        int[] arr6 = {10, 20, 30, 20, 40, 10, 50};

        // 7
        int[] arr7 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        // 8
        int[] arr8 = {0, 1, 0, 3, 12};

        // 9
        int[] arr9 = {2, 7, 11, 15};

        // 10
        int[] arr10 = {1, 3, 5, 7};
        int[] arr11 = {2, 4, 6, 8};


        System.out.println("===== ARRAY PROGRAMS =====\n");

        findLargestSmallest(arr1);

        findSecondLargest(arr2);

        reverseArray(arr3);

        removeDuplicates(arr4);

        findMissingNumber(arr5, 6);

        findDuplicates(arr6);

        kadaneAlgorithm(arr7);

        moveZeroes(arr8);

        twoSum(arr9, 9);

        mergeSortedArrays(arr10, arr11);
    }
}