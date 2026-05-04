package linkedlist;

public class linkedlist_4 {



    //Reverse K Nodes in Linked List (Recursion)
    public static Node reverseK(Node head, int k) {
    Node curr = head;
    Node prev = null;
    Node next = null;

    int count = 0;

    // Step 1: reverse first k nodes
    while (curr != null && count < k) {
        next = curr.next;
        curr.next = prev;
        prev = curr;
        curr = next;
        count++;
    }

    // Step 2: recursive call for remaining list
    if (next != null) {
        head.next = reverseK(next, k);
    }

    // Step 3: return new head
    return prev;
}

    class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }


    //reverse a linked list
    public static Node reverse(Node head){
        Node prev = null;
        Node curr = head;
        while(curr != null){
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

  


//palindrome linked list
  
  public static boolean isPalindrome(Node head) {
    if (head == null || head.next == null) return true;

    // Step 1: find middle
    Node slow = head, fast = head;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }

    // Step 2: reverse second half
    Node second = reverse(slow);

    // Step 3: compare both halves
    Node first = head;
    while (second != null) {
        if (first.data != second.data) return false;
        first = first.next;
        second = second.next;
    }

    return true;
}


//intersection of two linked lists

public static Node getIntersection(Node a, Node b) {
    Node p1 = a;
    Node p2 = b;

    while (p1 != p2) {
        p1 = (p1 == null) ? b : p1.next;
        p2 = (p2 == null) ? a : p2.next;
    }

    return p1; // either intersection or null
}

    public static void main(String[] args) {
        
    }

    
}
