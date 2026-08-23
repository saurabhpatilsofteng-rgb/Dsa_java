package LinkedListJava;

public class Main {

    // Node class
    static class Node {

        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }


    // Helper: Create linked list
    static Node createList(int[] arr) {

        if (arr.length == 0) {
            return null;
        }

        Node head = new Node(arr[0]);
        Node current = head;

        for (int i = 1; i < arr.length; i++) {

            current.next = new Node(arr[i]);
            current = current.next;
        }

        return head;
    }


    // Helper: Print linked list
    static void printList(Node head) {

        Node current = head;

        while (current != null) {

            System.out.print(current.data);

            if (current.next != null) {
                System.out.print(" -> ");
            }

            current = current.next;
        }

        System.out.println();
    }


    // 1. Traverse a linked list
    static void traverse(Node head) {

        System.out.print("1. Traverse: ");

        Node current = head;

        while (current != null) {

            System.out.print(current.data + " ");

            current = current.next;
        }

        System.out.println();
    }


    // 2. Reverse a linked list
    static Node reverse(Node head) {

        Node previous = null;
        Node current = head;

        while (current != null) {

            Node next = current.next;

            current.next = previous;

            previous = current;
            current = next;
        }

        return previous;
    }


    // 3. Find middle of linked list
    static void findMiddle(Node head) {

        Node slow = head;
        Node fast = head;

        while (fast != null
                && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;
        }

        System.out.println(
                "3. Middle Element: "
                        + slow.data
        );
    }


    // 4. Detect a cycle
    static boolean detectCycle(Node head) {

        Node slow = head;
        Node fast = head;

        while (fast != null
                && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }

        return false;
    }


    // 5. Find starting node of a cycle
    static Node findCycleStart(Node head) {

        Node slow = head;
        Node fast = head;

        // Step 1: Detect cycle
        while (fast != null
                && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                break;
            }
        }

        // No cycle
        if (fast == null
                || fast.next == null) {

            return null;
        }

        // Step 2: Find starting node
        slow = head;

        while (slow != fast) {

            slow = slow.next;
            fast = fast.next;
        }

        return slow;
    }


    // 6. Remove Nth node from the end
    static Node removeNthFromEnd(
            Node head,
            int n) {

        Node dummy = new Node(0);
        dummy.next = head;

        Node first = dummy;
        Node second = dummy;

        // Move first n positions
        for (int i = 0; i <= n; i++) {

            first = first.next;
        }

        // Move both pointers
        while (first != null) {

            first = first.next;
            second = second.next;
        }

        // Remove node
        second.next = second.next.next;

        return dummy.next;
    }


    // 7. Merge two sorted linked lists
    static Node mergeSortedLists(
            Node head1,
            Node head2) {

        Node dummy = new Node(0);
        Node current = dummy;

        while (head1 != null
                && head2 != null) {

            if (head1.data <= head2.data) {

                current.next = head1;
                head1 = head1.next;

            } else {

                current.next = head2;
                head2 = head2.next;
            }

            current = current.next;
        }

        if (head1 != null) {
            current.next = head1;
        }

        if (head2 != null) {
            current.next = head2;
        }

        return dummy.next;
    }


    // 8. Find intersection point of two linked lists
    static Node findIntersection(
            Node head1,
            Node head2) {

        Node p1 = head1;
        Node p2 = head2;

        while (p1 != p2) {

            if (p1 == null) {
                p1 = head2;
            } else {
                p1 = p1.next;
            }

            if (p2 == null) {
                p2 = head1;
            } else {
                p2 = p2.next;
            }
        }

        return p1;
    }


    // 9. Check whether linked list is palindrome
    static boolean isPalindrome(Node head) {

        if (head == null
                || head.next == null) {

            return true;
        }

        // Find middle
        Node slow = head;
        Node fast = head;

        while (fast != null
                && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;
        }

        // Reverse second half
        Node secondHalf = reverse(slow);

        Node firstHalf = head;

        // Compare both halves
        while (secondHalf != null) {

            if (firstHalf.data
                    != secondHalf.data) {

                return false;
            }

            firstHalf = firstHalf.next;
            secondHalf = secondHalf.next;
        }

        return true;
    }


    // 10. Sort a linked list
    // Merge Sort
    static Node sortList(Node head) {

        if (head == null
                || head.next == null) {

            return head;
        }

        // Find middle
        Node slow = head;
        Node fast = head.next;

        while (fast != null
                && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;
        }

        // Split list
        Node second = slow.next;
        slow.next = null;

        // Sort both halves
        Node left = sortList(head);
        Node right = sortList(second);

        // Merge
        return mergeSortedLists(left, right);
    }


    public static void main(String[] args) {

        System.out.println(
                "========== LINKED LIST PROGRAMS ==========\n"
        );


        // 1. Traverse
        Node list1 =
                createList(
                        new int[]{10, 20, 30, 40, 50}
                );

        traverse(list1);


        // 2. Reverse
        Node list2 =
                createList(
                        new int[]{10, 20, 30, 40, 50}
                );

        list2 = reverse(list2);

        System.out.print("2. Reversed List: ");
        printList(list2);


        // 3. Find middle
        Node list3 =
                createList(
                        new int[]{10, 20, 30, 40, 50}
                );

        findMiddle(list3);


        // 4. Detect cycle
        Node list4 =
                createList(
                        new int[]{10, 20, 30, 40, 50}
                );

        // Create cycle:
        // 50 -> 30
        list4.next.next.next.next.next =
                list4.next.next;

        System.out.println(
                "4. Cycle Detected: "
                        + detectCycle(list4)
        );


        // 5. Find cycle starting node
        Node cycleStart =
                findCycleStart(list4);

        if (cycleStart != null) {

            System.out.println(
                    "5. Cycle Starts At: "
                            + cycleStart.data
            );
        }


        // 6. Remove Nth node from end
        Node list6 =
                createList(
                        new int[]{10, 20, 30, 40, 50}
                );

        list6 =
                removeNthFromEnd(list6, 2);

        System.out.print(
                "6. After Removing 2nd From End: "
        );

        printList(list6);


        // 7. Merge two sorted lists
        Node list7 =
                createList(
                        new int[]{1, 3, 5, 7}
                );

        Node list8 =
                createList(
                        new int[]{2, 4, 6, 8}
                );

        Node merged =
                mergeSortedLists(list7, list8);

        System.out.print(
                "7. Merged Sorted Lists: "
        );

        printList(merged);


        // 8. Intersection point
        Node common =
                createList(
                        new int[]{30, 40, 50}
                );

        Node headA =
                new Node(10);

        headA.next = new Node(20);
        headA.next.next = common;

        Node headB =
                new Node(15);

        headB.next = common;

        Node intersection =
                findIntersection(headA, headB);

        if (intersection != null) {

            System.out.println(
                    "8. Intersection Point: "
                            + intersection.data
            );
        }


        // 9. Palindrome
        Node list9 =
                createList(
                        new int[]{1, 2, 3, 2, 1}
                );

        System.out.println(
                "9. Is Palindrome: "
                        + isPalindrome(list9)
        );


        // 10. Sort linked list
        Node list10 =
                createList(
                        new int[]{40, 10, 30, 20, 50}
                );

        list10 = sortList(list10);

        System.out.print(
                "10. Sorted Linked List: "
        );

        printList(list10);
    }
}
