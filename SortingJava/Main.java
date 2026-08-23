import java.util.*;

public class Main {

    // =========================================================
    // 1. Bubble Sort
    // =========================================================

    static void bubbleSort(int[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {

            boolean swapped = false;

            for (int j = 0;
                 j < arr.length - i - 1;
                 j++) {

                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }


    // =========================================================
    // 2. Selection Sort
    // =========================================================

    static void selectionSort(int[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {

            int minIndex = i;

            for (int j = i + 1;
                 j < arr.length;
                 j++) {

                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }


    // =========================================================
    // 3. Insertion Sort
    // =========================================================

    static void insertionSort(int[] arr) {

        for (int i = 1; i < arr.length; i++) {

            int key = arr[i];

            int j = i - 1;

            while (j >= 0
                    && arr[j] > key) {

                arr[j + 1] = arr[j];

                j--;
            }

            arr[j + 1] = key;
        }
    }


    // =========================================================
    // 4. Merge Sort
    // =========================================================

    static void mergeSort(
            int[] arr,
            int left,
            int right) {

        if (left >= right) {
            return;
        }

        int mid =
                left + (right - left) / 2;

        mergeSort(arr, left, mid);

        mergeSort(arr, mid + 1, right);

        merge(arr, left, mid, right);
    }


    static void merge(
            int[] arr,
            int left,
            int mid,
            int right) {

        int[] temp =
                new int[right - left + 1];

        int i = left;
        int j = mid + 1;
        int k = 0;

        while (i <= mid
                && j <= right) {

            if (arr[i] <= arr[j]) {

                temp[k++] = arr[i++];

            } else {

                temp[k++] = arr[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        while (j <= right) {
            temp[k++] = arr[j++];
        }

        for (int x = 0;
             x < temp.length;
             x++) {

            arr[left + x] = temp[x];
        }
    }


    // =========================================================
    // 5. Quick Sort
    // =========================================================

    static void quickSort(
            int[] arr,
            int low,
            int high) {

        if (low < high) {

            int pivotIndex =
                    partition(
                            arr,
                            low,
                            high
                    );

            quickSort(
                    arr,
                    low,
                    pivotIndex - 1
            );

            quickSort(
                    arr,
                    pivotIndex + 1,
                    high
            );
        }
    }


    static int partition(
            int[] arr,
            int low,
            int high) {

        int pivot = arr[high];

        int i = low - 1;

        for (int j = low;
             j < high;
             j++) {

            if (arr[j] < pivot) {

                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }


    // =========================================================
    // 6. Sort Array of 0s, 1s and 2s
    // Dutch National Flag Algorithm
    // =========================================================

    static void sort012(int[] arr) {

        int low = 0;
        int mid = 0;
        int high = arr.length - 1;

        while (mid <= high) {

            if (arr[mid] == 0) {

                swap(arr, low, mid);

                low++;
                mid++;

            } else if (arr[mid] == 1) {

                mid++;

            } else {

                swap(arr, mid, high);

                high--;
            }
        }
    }


    // =========================================================
    // 7. Sort a Nearly Sorted Array
    // =========================================================

    static void sortNearlySorted(
            int[] arr,
            int k) {

        PriorityQueue<Integer> minHeap =
                new PriorityQueue<>();

        int index = 0;

        // Add first k + 1 elements
        for (int i = 0;
             i <= k && i < arr.length;
             i++) {

            minHeap.add(arr[i]);
        }

        for (int i = k + 1;
             i < arr.length;
             i++) {

            arr[index++] =
                    minHeap.poll();

            minHeap.add(arr[i]);
        }

        while (!minHeap.isEmpty()) {

            arr[index++] =
                    minHeap.poll();
        }
    }


    // =========================================================
    // 8. Kth Smallest Element
    // =========================================================

    static int kthSmallest(
            int[] arr,
            int k) {

        PriorityQueue<Integer> maxHeap =
                new PriorityQueue<>(
                        Collections.reverseOrder()
                );

        for (int num : arr) {

            maxHeap.add(num);

            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }

        return maxHeap.peek();
    }


    // =========================================================
    // 9. Kth Largest Element
    // =========================================================

    static int kthLargest(
            int[] arr,
            int k) {

        PriorityQueue<Integer> minHeap =
                new PriorityQueue<>();

        for (int num : arr) {

            minHeap.add(num);

            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        return minHeap.peek();
    }


    // =========================================================
    // 10. Merge Two Sorted Arrays
    // =========================================================

    static int[] mergeSortedArrays(
            int[] arr1,
            int[] arr2) {

        int[] result =
                new int[
                        arr1.length
                                + arr2.length
                ];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < arr1.length
                && j < arr2.length) {

            if (arr1[i] <= arr2[j]) {

                result[k++] =
                        arr1[i++];

            } else {

                result[k++] =
                        arr2[j++];
            }
        }

        while (i < arr1.length) {
            result[k++] = arr1[i++];
        }

        while (j < arr2.length) {
            result[k++] = arr2[j++];
        }

        return result;
    }


    // =========================================================
    // Helper: Swap
    // =========================================================

    static void swap(
            int[] arr,
            int i,
            int j) {

        int temp = arr[i];

        arr[i] = arr[j];

        arr[j] = temp;
    }


    // =========================================================
    // MAIN METHOD
    // =========================================================

    public static void main(String[] args) {

        System.out.println(
                "========== SORTING PROGRAMS ==========\n"
        );


        // -----------------------------------------------------
        // 1. Bubble Sort
        // -----------------------------------------------------

        int[] arr1 = {
                5, 3, 8, 4, 2
        };

        bubbleSort(arr1);

        System.out.println(
                "1. Bubble Sort: "
                        + Arrays.toString(arr1)
        );


        // -----------------------------------------------------
        // 2. Selection Sort
        // -----------------------------------------------------

        int[] arr2 = {
                64, 25, 12, 22, 11
        };

        selectionSort(arr2);

        System.out.println(
                "2. Selection Sort: "
                        + Arrays.toString(arr2)
        );


        // -----------------------------------------------------
        // 3. Insertion Sort
        // -----------------------------------------------------

        int[] arr3 = {
                12, 11, 13, 5, 6
        };

        insertionSort(arr3);

        System.out.println(
                "3. Insertion Sort: "
                        + Arrays.toString(arr3)
        );


        // -----------------------------------------------------
        // 4. Merge Sort
        // -----------------------------------------------------

        int[] arr4 = {
                38, 27, 43, 3, 9, 82, 10
        };

        mergeSort(
                arr4,
                0,
                arr4.length - 1
        );

        System.out.println(
                "4. Merge Sort: "
                        + Arrays.toString(arr4)
        );


        // -----------------------------------------------------
        // 5. Quick Sort
        // -----------------------------------------------------

        int[] arr5 = {
                10, 7, 8, 9, 1, 5
        };

        quickSort(
                arr5,
                0,
                arr5.length - 1
        );

        System.out.println(
                "5. Quick Sort: "
                        + Arrays.toString(arr5)
        );


        // -----------------------------------------------------
        // 6. Sort 0s, 1s and 2s
        // -----------------------------------------------------

        int[] arr6 = {
                2, 0, 2, 1, 1, 0
        };

        sort012(arr6);

        System.out.println(
                "6. Sort 0s, 1s and 2s: "
                        + Arrays.toString(arr6)
        );


        // -----------------------------------------------------
        // 7. Sort Nearly Sorted Array
        // -----------------------------------------------------

        int[] arr7 = {
                6, 5, 3, 2, 8, 10, 9
        };

        int k = 3;

        sortNearlySorted(
                arr7,
                k
        );

        System.out.println(
                "7. Nearly Sorted Array: "
                        + Arrays.toString(arr7)
        );


        // -----------------------------------------------------
        // 8. Kth Smallest
        // -----------------------------------------------------

        int[] arr8 = {
                7, 10, 4, 3, 20, 15
        };

        int kthSmall =
                kthSmallest(
                        arr8,
                        3
                );

        System.out.println(
                "8. 3rd Smallest: "
                        + kthSmall
        );


        // -----------------------------------------------------
        // 9. Kth Largest
        // -----------------------------------------------------

        int[] arr9 = {
                7, 10, 4, 3, 20, 15
        };

        int kthLarge =
                kthLargest(
                        arr9,
                        3
                );

        System.out.println(
                "9. 3rd Largest: "
                        + kthLarge
        );


        // -----------------------------------------------------
        // 10. Merge Two Sorted Arrays
        // -----------------------------------------------------

        int[] arr10 = {
                1, 3, 5, 7
        };

        int[] arr11 = {
                2, 4, 6, 8
        };

        int[] merged =
                mergeSortedArrays(
                        arr10,
                        arr11
                );

        System.out.println(
                "10. Merged Sorted Arrays: "
                        + Arrays.toString(merged)
        );
    }
}