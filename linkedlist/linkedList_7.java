package linkedlist;

import java.util.HashMap;
import java.util.Map;

public class linkedList_7 {

    //flatten Multiple Doubly Linked list
    public static Node flatten(Node head) {
    flattenDFS(head);
    return head;
}

private static Node flattenDFS(Node node) {
    Node curr = node;
    Node last = null;

    while (curr != null) {
        Node next = curr.next;

        if (curr.child != null) {
            Node childTail = flattenDFS(curr.child);

            // connect curr -> child
            curr.next = curr.child;
            curr.child.prev = curr;

            // connect childTail -> next
            if (next != null) {
                childTail.next = next;
                next.prev = childTail;
            }

            curr.child = null;
            last = childTail;
        } else {
            last = curr;
        }

        curr = next;
    }

    return last;
}





//Deep Copy Linked List with Random Pointer

public static Node copyRandomList(Node head) {
    Map<Node, Node> map = new HashMap<>();

    Node curr = head;

    // create copy nodes
    while (curr != null) {
        map.put(curr, new Node(curr.data));
        curr = curr.next;
    }

    curr = head;

    // assign next and random
    while (curr != null) {
        Node copy = map.get(curr);
        copy.next = map.get(curr.next);
        copy.random = map.get(curr.random);
        curr = curr.next;
    }

    return map.get(head);
}


//aprrcho 2 Optimized (No Extra Space
public static Node copyRandomListOptimized(Node head) {
    if (head == null) return null;

    Node curr = head;

    // Step 1: interleave
    while (curr != null) {
        Node copy = new Node(curr.data);
        copy.next = curr.next;
        curr.next = copy;
        curr = copy.next;
    }

    // Step 2: random pointers
    curr = head;
    while (curr != null) {
        if (curr.random != null) {
            curr.next.random = curr.random.next;
        }
        curr = curr.next.next;
    }

    // Step 3: separate lists
    curr = head;
    Node dummy = new Node(0);
    Node copyTail = dummy;

    while (curr != null) {
        Node copy = curr.next;

        curr.next = copy.next;
        copyTail.next = copy;

        copyTail = copy;
        curr = curr.next;
    }

    return dummy.next;
}
    
}
