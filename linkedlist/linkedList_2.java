package linkedlist;

public class linkedList_2 {


    //create node class
    class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;
        }

    }

    //method to detect start of cycle
    public static Node detectCycleStart(Node head){
        Node slow = head;
        Node fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;


            if(slow == fast){
                

                //step 2 : find the start of cycle
                slow = head;

                while(slow != fast){
                    slow = slow.next;
                    fast = fast.next;
                }
                return slow; //start of cycle
            }
        }

        return null;
    }


    //method to detect cycle
    public static boolean detectCycle(Node head){
        Node slow = head;
        Node fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast){
                return true;
            }

        }

        return false;
    }

    //Detect loop in the linked list 

    public static void main(String[] args){

        //create nodes
        Node head = new Node(1);
        Node second = new Node(2);
        Node third = new Node(3);
        Node fourth = new Node(4);


        //link nodes
        head.next = second;
        second.next = third;
        third.next = fourth;

        //create a loop
        fourth.next = second;

        //check cycle
        boolean cycle = detectCycle(head);

        if(cycle){
            System.out.println("there is a loop in the linked list");
        }
        else{
            System.out.println("there is no loop in the linked lisr");
        }


        //get cycle start node
    Node cycleStart = detectCycleStart(head);

    if(cycleStart != null){
        System.out.println("the start of the loop is: " + cycleStart.data);
    }
    else{
        System.out.println("there is no loop in the linked list");
    }









    }


    
}
