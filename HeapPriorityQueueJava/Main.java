import java.util.*;

public class Main {

    // =========================================================
    // Heap Class
    // =========================================================

    static class MinHeap {

        private int[] heap;
        private int size;

        MinHeap(int capacity) {
            heap = new int[capacity];
            size = 0;
        }

        // -----------------------------------------------------
        // 3. Insert into Min Heap
        // -----------------------------------------------------

        void insert(int value) {

            if (size == heap.length) {
                System.out.println("Heap is full");
                return;
            }

            heap[size] = value;

            int index = size;

            size++;

            // Move element upward
            while (index > 0) {

                int parent =
                        (index - 1) / 2;

                if (heap[parent] <= heap[index]) {
                    break;
                }

                swap(parent, index);

                index = parent;
            }
        }

        // -----------------------------------------------------
        // 4. Delete from Min Heap
        // -----------------------------------------------------

        int delete() {

            if (size == 0) {
                throw new RuntimeException(
                        "Heap is empty"
                );
            }

            int result = heap[0];

            heap[0] = heap[size - 1];

            size--;

            heapifyDown(0);

            return result;
        }

        // -----------------------------------------------------
        // Heapify Down
        // -----------------------------------------------------

        void heapifyDown(int index) {

            while (true) {

                int left =
                        2 * index + 1;

                int right =
                        2 * index + 2;

                int smallest = index;

                if (left < size
                        && heap[left]
                        < heap[smallest]) {

                    smallest = left;
                }

                if (right < size
                        && heap[right]
                        < heap[smallest]) {

                    smallest = right;
                }

                if (smallest == index) {
                    break;
                }

                swap(index, smallest);

                index = smallest;
            }
        }

        // -----------------------------------------------------
        // Print Heap
        // -----------------------------------------------------

        void printHeap() {

            for (int i = 0;
                 i < size;
                 i++) {

                System.out.print(
                        heap[i] + " "
                );
            }

            System.out.println();
        }

        // -----------------------------------------------------
        // Swap
        // -----------------------------------------------------

        void swap(int i, int j) {

            int temp = heap[i];

            heap[i] = heap[j];

            heap[j] = temp;
        }
    }


    // =========================================================
    // 1. Implement Min Heap
    // =========================================================

    static PriorityQueue<Integer>
    createMinHeap() {

        return new PriorityQueue<>();
    }


    // =========================================================
    // 2. Implement Max Heap
    // =========================================================

    static PriorityQueue<Integer>
    createMaxHeap() {

        return new PriorityQueue<>(
                Collections.reverseOrder()
        );
    }


    // =========================================================
    // 5. Heapify an Array
    // Min Heap
    // =========================================================

    static void heapifyArray(int[] arr) {

        int n = arr.length;

        // Start from last non-leaf node
        for (int i = n / 2 - 1;
             i >= 0;
             i--) {

            heapify(arr, n, i);
        }
    }


    static void heapify(
            int[] arr,
            int n,
            int index) {

        int smallest = index;

        int left =
                2 * index + 1;

        int right =
                2 * index + 2;

        if (left < n
                && arr[left]
                < arr[smallest]) {

            smallest = left;
        }

        if (right < n
                && arr[right]
                < arr[smallest]) {

            smallest = right;
        }

        if (smallest != index) {

            swap(
                    arr,
                    index,
                    smallest
            );

            heapify(
                    arr,
                    n,
                    smallest
            );
        }
    }


    // =========================================================
    // 6. Heap Sort
    // =========================================================

    static void heapSort(int[] arr) {

        int n = arr.length;

        // Build Max Heap
        for (int i = n / 2 - 1;
             i >= 0;
             i--) {

            maxHeapify(
                    arr,
                    n,
                    i
            );
        }

        // Move maximum to end
        for (int i = n - 1;
             i > 0;
             i--) {

            swap(
                    arr,
                    0,
                    i
            );

            maxHeapify(
                    arr,
                    i,
                    0
            );
        }
    }


    static void maxHeapify(
            int[] arr,
            int n,
            int index) {

        int largest = index;

        int left =
                2 * index + 1;

        int right =
                2 * index + 2;

        if (left < n
                && arr[left]
                > arr[largest]) {

            largest = left;
        }

        if (right < n
                && arr[right]
                > arr[largest]) {

            largest = right;
        }

        if (largest != index) {

            swap(
                    arr,
                    index,
                    largest
            );

            maxHeapify(
                    arr,
                    n,
                    largest
            );
        }
    }


    // =========================================================
    // 7. Find Kth Largest Element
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
    // 8. Find Kth Smallest Element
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
    // 9. Top K Frequent Elements
    // =========================================================

    static List<Integer> topKFrequent(
            int[] arr,
            int k) {

        Map<Integer, Integer> frequency =
                new HashMap<>();

        // Count frequency
        for (int num : arr) {

            frequency.put(
                    num,
                    frequency.getOrDefault(
                            num,
                            0
                    ) + 1
            );
        }


        // Min Heap based on frequency
        PriorityQueue<Integer> minHeap =
                new PriorityQueue<>(
                        (a, b) ->
                                frequency.get(a)
                                        -
                                frequency.get(b)
                );


        for (int num : frequency.keySet()) {

            minHeap.add(num);

            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }


        List<Integer> result =
                new ArrayList<>();

        while (!minHeap.isEmpty()) {

            result.add(
                    minHeap.poll()
            );
        }

        Collections.reverse(result);

        return result;
    }


    // =========================================================
    // 10. Merge K Sorted Arrays
    // =========================================================

    static class Element {

        int value;
        int arrayIndex;
        int elementIndex;

        Element(
                int value,
                int arrayIndex,
                int elementIndex) {

            this.value = value;
            this.arrayIndex = arrayIndex;
            this.elementIndex =
                    elementIndex;
        }
    }


    static int[] mergeKSortedArrays(
            int[][] arrays) {

        PriorityQueue<Element> minHeap =
                new PriorityQueue<>(
                        (a, b) ->
                                a.value - b.value
                );


        int totalSize = 0;


        // Add first element
        // from every array
        for (int i = 0;
             i < arrays.length;
             i++) {

            totalSize += arrays[i].length;

            if (arrays[i].length > 0) {

                minHeap.add(
                        new Element(
                                arrays[i][0],
                                i,
                                0
                        )
                );
            }
        }


        int[] result =
                new int[totalSize];

        int index = 0;


        while (!minHeap.isEmpty()) {

            Element current =
                    minHeap.poll();

            result[index++] =
                    current.value;


            int nextIndex =
                    current.elementIndex + 1;


            if (nextIndex
                    < arrays[
                            current.arrayIndex
                    ].length) {

                minHeap.add(
                        new Element(
                                arrays[
                                        current.arrayIndex
                                ][nextIndex],

                                current.arrayIndex,

                                nextIndex
                        )
                );
            }
        }

        return result;
    }


    // =========================================================
    // Helper Swap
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
                "========== HEAP PROGRAMS ==========\n"
        );


        // -----------------------------------------------------
        // 1. Implement Min Heap
        // -----------------------------------------------------

        PriorityQueue<Integer> minHeap =
                createMinHeap();

        minHeap.add(30);
        minHeap.add(10);
        minHeap.add(20);
        minHeap.add(5);

        System.out.println(
                "1. Min Heap: "
                        + minHeap
        );

        System.out.println(
                "   Minimum Element: "
                        + minHeap.peek()
        );


        // -----------------------------------------------------
        // 2. Implement Max Heap
        // -----------------------------------------------------

        PriorityQueue<Integer> maxHeap =
                createMaxHeap();

        maxHeap.add(30);
        maxHeap.add(10);
        maxHeap.add(20);
        maxHeap.add(5);

        System.out.println(
                "2. Max Heap: "
                        + maxHeap
        );

        System.out.println(
                "   Maximum Element: "
                        + maxHeap.peek()
        );


        // -----------------------------------------------------
        // 3. Insert into Heap
        // -----------------------------------------------------

        MinHeap customHeap =
                new MinHeap(10);

        customHeap.insert(40);
        customHeap.insert(20);
        customHeap.insert(10);
        customHeap.insert(30);
        customHeap.insert(5);

        System.out.print(
                "3. After Heap Insert: "
        );

        customHeap.printHeap();


        // -----------------------------------------------------
        // 4. Delete from Heap
        // -----------------------------------------------------

        int deleted =
                customHeap.delete();

        System.out.println(
                "4. Deleted Element: "
                        + deleted
        );

        System.out.print(
                "   Heap After Delete: "
        );

        customHeap.printHeap();


        // -----------------------------------------------------
        // 5. Heapify an Array
        // -----------------------------------------------------

        int[] arr5 = {
                10, 5, 20, 2, 15, 30
        };

        heapifyArray(arr5);

        System.out.println(
                "5. Heapified Array: "
                        + Arrays.toString(
                                arr5
                        )
        );


        // -----------------------------------------------------
        // 6. Heap Sort
        // -----------------------------------------------------

        int[] arr6 = {
                5, 3, 8, 4, 2, 7
        };

        heapSort(arr6);

        System.out.println(
                "6. Heap Sort: "
                        + Arrays.toString(
                                arr6
                        )
        );


        // -----------------------------------------------------
        // 7. Kth Largest
        // -----------------------------------------------------

        int[] arr7 = {
                3, 2, 1, 5, 6, 4
        };

        int kthLarge =
                kthLargest(
                        arr7,
                        2
                );

        System.out.println(
                "7. 2nd Largest: "
                        + kthLarge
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
        // 9. Top K Frequent Elements
        // -----------------------------------------------------

        int[] arr9 = {
                1, 1, 1,
                2, 2,
                3, 3,
                4
        };

        List<Integer> topK =
                topKFrequent(
                        arr9,
                        2
                );

        System.out.println(
                "9. Top 2 Frequent: "
                        + topK
        );


        // -----------------------------------------------------
        // 10. Merge K Sorted Arrays
        // -----------------------------------------------------

        int[][] arrays = {

                {1, 4, 7},

                {2, 5, 8},

                {3, 6, 9}
        };

        int[] merged =
                mergeKSortedArrays(
                        arrays
                );

        System.out.println(
                "10. Merge K Sorted Arrays: "
                        + Arrays.toString(
                                merged
                        )
        );
    }
}