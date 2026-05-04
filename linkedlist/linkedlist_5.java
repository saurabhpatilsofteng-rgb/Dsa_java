package linkedlist;

import java.util.PriorityQueue;

public class linkedlist_5 {


    //NOde class
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    //merge two sorted linked lists
    public static Node mergeTwoLists(Node a, Node b){
        Node dummy = new Node(0); //dummy head
        Node tail = dummy;


        while(a != null && b!= null){
            if(a.data <= b.data){
                tail.next = a;
                a = a.next;
            }else {
                tail.next = b;
                b = b.next;
            }
            
            tail = tail.next;

           


        }

         if(a != null) tail.next = a;
            if(b != null) tail.next = b;

            return dummy.next;
    }


    //merge k sorted lists using min heap
    public static Node mergeKLists(Node[] lists){

        PriorityQueue<Node> pq  = new PriorityQueue<>(
            (a,b) -> a.data - b.data
        );


        //Add first node of each list
        for(Node node : lists){
            if(node != null){
                pq.add(node);
            }

        }


        Node dummy = new Node(0);
        Node tail = dummy;

        while(!pq.isEmpty()){
            Node min = pq.poll();

            tail.next = min;
            tail = tail.next;


            if(min.next !=null){
                pq.add(min.next);
            }
        }

        return dummy.next;


    }


    




    
    
}
