import java.util.*;

public class Main {

    // =========================================================
    // 1. Queue using Array
    // =========================================================

    static class ArrayQueue {

        int[] queue;
        int front = 0;
        int rear = -1;

        ArrayQueue(int size) {
            queue = new int[size];
        }

        void enqueue(int value) {

            if (rear == queue.length - 1) {
                System.out.println("Queue Overflow");
                return;
            }

            queue[++rear] = value;
        }

        int dequeue() {

            if (front > rear) {
                System.out.println("Queue Underflow");
                return -1;
            }

            return queue[front++];
        }

        int peek() {

            if (front > rear) {
                return -1;
            }

            return queue[front];
        }

        boolean isEmpty() {
            return front > rear;
        }
    }


    // =========================================================
    // 2. Queue using Linked List
    // =========================================================

    static class QueueNode {

        int data;
        QueueNode next;

        QueueNode(int data) {
            this.data = data;
        }
    }

    static class LinkedListQueue {

        QueueNode front;
        QueueNode rear;

        void enqueue(int value) {

            QueueNode newNode =
                    new QueueNode(value);

            if (rear == null) {

                front = rear = newNode;

            } else {

                rear.next = newNode;
                rear = newNode;
            }
        }

        int dequeue() {

            if (front == null) {
                return -1;
            }

            int value = front.data;

            front = front.next;

            if (front == null) {
                rear = null;
            }

            return value;
        }

        int peek() {

            if (front == null) {
                return -1;
            }

            return front.data;
        }
    }


    // =========================================================
    // 3. Circular Queue
    // =========================================================

    static class CircularQueue {

        int[] queue;
        int front = -1;
        int rear = -1;
        int size;

        CircularQueue(int size) {
            this.size = size;
            queue = new int[size];
        }

        boolean isFull() {
            return (rear + 1) % size == front;
        }

        boolean isEmpty() {
            return front == -1;
        }

        void enqueue(int value) {

            if (isFull()) {
                System.out.println(
                        "Circular Queue Full"
                );
                return;
            }

            if (isEmpty()) {
                front = 0;
            }

            rear = (rear + 1) % size;

            queue[rear] = value;
        }

        int dequeue() {

            if (isEmpty()) {
                return -1;
            }

            int value = queue[front];

            if (front == rear) {

                front = -1;
                rear = -1;

            } else {

                front = (front + 1) % size;
            }

            return value;
        }

        int peek() {

            if (isEmpty()) {
                return -1;
            }

            return queue[front];
        }
    }


    // =========================================================
    // 4. Queue using Two Stacks
    // =========================================================

    static class QueueUsingTwoStacks {

        Stack<Integer> stack1 =
                new Stack<>();

        Stack<Integer> stack2 =
                new Stack<>();

        void enqueue(int value) {

            stack1.push(value);
        }

        int dequeue() {

            if (stack2.isEmpty()) {

                while (!stack1.isEmpty()) {

                    stack2.push(
                            stack1.pop()
                    );
                }
            }

            if (stack2.isEmpty()) {
                return -1;
            }

            return stack2.pop();
        }

        int peek() {

            if (stack2.isEmpty()) {

                while (!stack1.isEmpty()) {

                    stack2.push(
                            stack1.pop()
                    );
                }
            }

            if (stack2.isEmpty()) {
                return -1;
            }

            return stack2.peek();
        }
    }


    // =========================================================
    // 5. Stack using Two Queues
    // =========================================================

    static class StackUsingTwoQueues {

        Queue<Integer> queue1 =
                new LinkedList<>();

        Queue<Integer> queue2 =
                new LinkedList<>();

        void push(int value) {

            queue2.add(value);

            while (!queue1.isEmpty()) {

                queue2.add(
                        queue1.remove()
                );
            }

            Queue<Integer> temp =
                    queue1;

            queue1 = queue2;
            queue2 = temp;
        }

        int pop() {

            if (queue1.isEmpty()) {
                return -1;
            }

            return queue1.remove();
        }

        int peek() {

            if (queue1.isEmpty()) {
                return -1;
            }

            return queue1.peek();
        }
    }


    // =========================================================
    // 6. Reverse a Queue
    // =========================================================

    static void reverseQueue(
            Queue<Integer> queue) {

        Stack<Integer> stack =
                new Stack<>();

        while (!queue.isEmpty()) {

            stack.push(queue.remove());
        }

        while (!stack.isEmpty()) {

            queue.add(stack.pop());
        }
    }


    // =========================================================
    // 7. Generate Binary Numbers using Queue
    // =========================================================

    static void generateBinaryNumbers(int n) {

        Queue<String> queue =
                new LinkedList<>();

        queue.add("1");

        System.out.print(
                "7. Binary Numbers: "
        );

        for (int i = 0; i < n; i++) {

            String current =
                    queue.remove();

            System.out.print(
                    current + " "
            );

            queue.add(current + "0");
            queue.add(current + "1");
        }

        System.out.println();
    }


    // =========================================================
    // 8. First Non-Repeating Character using Queue
    // =========================================================

    static void firstNonRepeatingCharacter(
            String str) {

        int[] frequency =
                new int[256];

        Queue<Character> queue =
                new LinkedList<>();

        System.out.print(
                "8. First Non-Repeating Characters: "
        );

        for (char ch :
                str.toCharArray()) {

            frequency[ch]++;

            queue.add(ch);

            while (!queue.isEmpty()
                    && frequency[queue.peek()] > 1) {

                queue.remove();
            }

            if (queue.isEmpty()) {

                System.out.print("-1 ");

            } else {

                System.out.print(
                        queue.peek() + " "
                );
            }
        }

        System.out.println();
    }


    // =========================================================
    // 9. Sliding Window Maximum using Deque
    // =========================================================

    static void slidingWindowMaximum(
            int[] arr,
            int k) {

        Deque<Integer> deque =
                new ArrayDeque<>();

        System.out.print(
                "9. Sliding Window Maximum: "
        );

        for (int i = 0;
             i < arr.length;
             i++) {

            // Remove indexes outside window
            while (!deque.isEmpty()
                    && deque.peekFirst()
                    <= i - k) {

                deque.removeFirst();
            }

            // Remove smaller elements
            while (!deque.isEmpty()
                    && arr[deque.peekLast()]
                    <= arr[i]) {

                deque.removeLast();
            }

            deque.addLast(i);

            // Window reached size K
            if (i >= k - 1) {

                System.out.print(
                        arr[deque.peekFirst()]
                                + " "
                );
            }
        }

        System.out.println();
    }


    // =========================================================
    // 10. Priority Queue
    // =========================================================

    static void priorityQueueExample() {

        PriorityQueue<Integer> queue =
                new PriorityQueue<>();

        queue.add(30);
        queue.add(10);
        queue.add(50);
        queue.add(20);
        queue.add(5);

        System.out.print(
                "10. Priority Queue: "
        );

        while (!queue.isEmpty()) {

            System.out.print(
                    queue.poll() + " "
            );
        }

        System.out.println();
    }


    // =========================================================
    // MAIN METHOD
    // =========================================================

    public static void main(String[] args) {

        System.out.println(
                "========== QUEUE PROGRAMS ==========\n"
        );


        // -----------------------------------------------------
        // 1. Queue using Array
        // -----------------------------------------------------

        ArrayQueue arrayQueue =
                new ArrayQueue(5);

        arrayQueue.enqueue(10);
        arrayQueue.enqueue(20);
        arrayQueue.enqueue(30);

        System.out.println(
                "1. Array Queue Peek: "
                        + arrayQueue.peek()
        );

        System.out.println(
                "   Array Queue Dequeue: "
                        + arrayQueue.dequeue()
        );


        // -----------------------------------------------------
        // 2. Queue using Linked List
        // -----------------------------------------------------

        LinkedListQueue linkedQueue =
                new LinkedListQueue();

        linkedQueue.enqueue(100);
        linkedQueue.enqueue(200);
        linkedQueue.enqueue(300);

        System.out.println(
                "2. Linked List Queue Peek: "
                        + linkedQueue.peek()
        );

        System.out.println(
                "   Linked List Queue Dequeue: "
                        + linkedQueue.dequeue()
        );


        // -----------------------------------------------------
        // 3. Circular Queue
        // -----------------------------------------------------

        CircularQueue circularQueue =
                new CircularQueue(3);

        circularQueue.enqueue(10);
        circularQueue.enqueue(20);
        circularQueue.enqueue(30);

        System.out.println(
                "3. Circular Queue Dequeue: "
                        + circularQueue.dequeue()
        );

        circularQueue.enqueue(40);

        System.out.println(
                "   Circular Queue Peek: "
                        + circularQueue.peek()
        );


        // -----------------------------------------------------
        // 4. Queue using Two Stacks
        // -----------------------------------------------------

        QueueUsingTwoStacks queueStacks =
                new QueueUsingTwoStacks();

        queueStacks.enqueue(10);
        queueStacks.enqueue(20);
        queueStacks.enqueue(30);

        System.out.println(
                "4. Queue Using Two Stacks Dequeue: "
                        + queueStacks.dequeue()
        );


        // -----------------------------------------------------
        // 5. Stack using Two Queues
        // -----------------------------------------------------

        StackUsingTwoQueues stackQueues =
                new StackUsingTwoQueues();

        stackQueues.push(10);
        stackQueues.push(20);
        stackQueues.push(30);

        System.out.println(
                "5. Stack Using Two Queues Pop: "
                        + stackQueues.pop()
        );


        // -----------------------------------------------------
        // 6. Reverse Queue
        // -----------------------------------------------------

        Queue<Integer> queue =
                new LinkedList<>();

        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);
        queue.add(50);

        reverseQueue(queue);

        System.out.println(
                "6. Reversed Queue: "
                        + queue
        );


        // -----------------------------------------------------
        // 7. Generate Binary Numbers
        // -----------------------------------------------------

        generateBinaryNumbers(10);


        // -----------------------------------------------------
        // 8. First Non-Repeating Character
        // -----------------------------------------------------

        String str =
                "aabc";

        firstNonRepeatingCharacter(str);


        // -----------------------------------------------------
        // 9. Sliding Window Maximum
        // -----------------------------------------------------

        int[] arr = {
                1, 3, -1, -3, 5, 3, 6, 7
        };

        slidingWindowMaximum(arr, 3);


        // -----------------------------------------------------
        // 10. Priority Queue
        // -----------------------------------------------------

        priorityQueueExample();
    }
}