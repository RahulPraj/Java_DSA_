package LinkedkList;

public class RemoveCycleLinkedList {
        //creating node class
    public static class Node{
        int data;
        Node next;

        //constructor function
        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    //defining static property of head and tail
    public static Node head;
    public static Node tail;

    //check Linkedlist is cyclelic/loop 
    public static boolean isCycle(){
        Node slow = head;
        Node fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next; //+1 increase
            fast = fast.next.next; //+2 increase
            if(slow == fast){
                return true;
            }
        }
        return false;
    }

    public static void removeCycle(){
        // detect the cycle
        Node slow = head;
        Node fast = head;
        boolean cycle = false;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                cycle=true;
                break;
            }
        }
        if(cycle == false){
            return ;
        }

        //find meeting point
        slow = head;
        Node prev=null; //last node describe
        while (slow != fast) {
            prev = fast;
            slow = slow.next; //1 step move
            fast = fast.next; //1 step move
        }

        //remove cycle -> last.next=null
        prev.next = null;
    }
    public static void main(String[] args) {
        head = new Node(1);
        Node temp = new Node(2);
        head.next = temp;
        head.next.next = new Node(3);
        head.next.next.next = temp;

        //cycle
        //1->2->3->2

        System.out.println(isCycle());
        removeCycle();
        System.out.println(isCycle());
    }
}
