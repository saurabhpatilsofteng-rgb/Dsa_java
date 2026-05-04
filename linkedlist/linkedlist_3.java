package linkedlist;

public class linkedlist_3 {

    //node class
   class Node{
      int data;
      Node next;
      Node(int data){
        this.data = data;
        this.next = null;
      }
   }

   //Delete given node (not the last)

   public static void deleteNode(Node node){

    if(node == null || node.next == null){
        throw new IllegalArgumentException("Cannot delete tail with this method");

        node.data = node.next.data; // copy next nodes data into current node
        node.next = node.next.next;

    }

    //delete last node
    public static void deletelastNode(Node head){
        Node temp = head;
       while(temp.next.next != null){
        temp = temp.next;
       }
       temp.next = null;
    }


   }

   //utility: print list
   public static void printList(Node head){
    Node temp = head;
    while(temp != null){
        System.out.println( temp.data +" ->");
        temp = temp.next;
    }
    System.out.println("null");
   }



   //reverse a linked list 
   public static Node reverse(Node head){
    Node prev = null;
    Node curr = head;


        while(curr != null){
            Node next = curr.next;  // save next node

            curr.next = prev; // reverse the pointer
            prev = curr; // move to next node
            curr = next;    //move curr forword


        }

        return prev; //new node
   }


   //recursive reverse
   public static Node reverseRec(Node head){

    if(head == null || head.next == null) return head;

    Node newHead = reverseRec(head.next);
    head.next.next = head;
    head.next = null;


    return newHead;

   }


   public static void main(String[] args){


    //build  list:1->2->3->4->5->null
    Node head = new Node(1);
    Node n2 = new Node(2);
    Node n3 = new Node( 3);
    Node n4 = new Node(4);
    Node n5 = new Node(5);

    head.next = n2;
    n2.next = n3;
    n3.next = n4;
    n4.next = n5;


    printList(head);
    deletelastNode(head); 
    printList(head);
    deleteNode(n2);

printList(head);
   
    

   }
    
}
