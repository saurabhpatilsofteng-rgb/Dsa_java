package linkedlist;

public class linkedlist_6 {


    //sort linked list (divide & conquer)
    public static Node sortList(Node head){

        if(head == null || head.next == null) {
            return head;
        }

        //Steps 1: find middle
        Node slow = head, fast = head, prev = null;


        while(fast != null && fast.next != null){
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        //split list
        prev.next = null; 

        //recursive sort 
        Node left = sortList(head);
        Node right = sortList(slow);


        return merge(left, right);

    }


    //merge function
    public static Node merge(Node a, Node b){
        Node dummy = new Node(0);
        Node tail = dummy;


        while(a != null && b != null){
            if(a.data <= b.data){
                tail.next = a;
                a = a.next;
            }
            else{
                tail.next = b;
                b = b.next;
            }

            tail = tail.next;
        }

        if(a != null) tail.next = a;
        if(b != null) tail.next = b;


        return dummy.next;
    }
    
}
