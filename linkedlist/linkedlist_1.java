package Dsa.linkedlist;

class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}


public class linkedlist_1 {

    class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    //find node in the linked list

        public static boolean findNode(Node head, int key){
            Node temp = head;
            while(temp != null){
                if(temp.data == key){
                    return true;
                }
                temp = temp.next;
            }
            return false;

        }

        public static void main(String[] aggs){
            Node head = new Node(1);
            head.next = new Node(2);
            head.next.next = new Node(3);
            int Key = 2;
            if(findNode(head, Key)){
                System.out.println("the key is found in the linked list");

            }
        }
    
}
