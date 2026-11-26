package LinkedkList;

/**
 * DETECT A LOOP / CYCLE IN A LINKED LIST
 *
 * 1. PROBLEM STATEMENT:
 *    - We are given a Linked List.
 *    - We have to check whether the Linked List contains a cycle
 *      (loop) or not.
 *
 *    - A cycle occurs when the last node points back to
 *      a previous node instead of pointing to null.
 *
 * 2. APPROACH - FLOYD'S CYCLE FINDING ALGORITHM:
 *    - We use two pointers:
 *
 *        slow = head;
 *        fast = head;
 *
 *    - Both pointers start from the first node.
 *
 * 3. HOW DO SLOW AND FAST POINTERS WORK?
 *
 *    - SLOW POINTER:
 *        Moves one node at a time.
 *
 *        slow = slow.next;
 *
 *    - FAST POINTER:
 *        Moves two nodes at a time.
 *
 *        fast = fast.next.next;
 *
 * 4. LOOP CONDITION:
 *
 *        while(fast != null && fast.next != null)
 *
 *    - Check whether fast and the next node of fast exist.
 *    - This ensures that fast can safely move two steps.
 *    - It also helps us detect when the Linked List ends.
 *
 * 5. CHECK WHETHER A CYCLE EXISTS:
 *
 *    - After moving both pointers, compare them:
 *
 *        if(slow == fast)
 *
 *    - If both pointers point to the same node,
 *      it means a cycle exists.
 *
 *    - Return true.
 *
 * 6. WHY DOES THIS ALGORITHM WORK?
 *
 *    - If there is no cycle:
 *        - Fast pointer will reach null.
 *        - The while loop will stop.
 *        - It means no cycle exists.
 *
 *    - If there is a cycle:
 *        - Slow and fast pointers will continue moving
 *          inside the loop.
 *        - Fast moves two steps while slow moves one step.
 *        - Eventually, fast will meet slow.
 *        - When both point to the same node, a cycle exists.
 *
 * 7. FINAL RESULT:
 *
 *    - If slow == fast, return true (Cycle exists).
 *    - If fast reaches null, return false (No cycle).
 *
 * 8. TIME AND SPACE COMPLEXITY:
 *
 *    - Time Complexity: O(N)
 *      Both pointers traverse the Linked List.
 *
 *    - Space Complexity: O(1)
 *      We use only two pointer variables.
 *
 * 9. IMPORTANT:
 *    - Slow moves +1 node.
 *    - Fast moves +2 nodes.
 *    - If they meet, a cycle exists.
 *    - If fast reaches null, no cycle exists.
 *
 *    This technique is called FLOYD'S CYCLE FINDING ALGORITHM.
 */


public class CycleLinkedList {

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
    // print size of linkedlist
    public static int size;

    // we create methods for operations
    //add()

    // adding first node in given node
    //time complexity - O(1)
    public void addFirst(int data){
        //step1 -> create new node
        Node newNode = new Node(data);
        size++;
        //if my head is null means no node then
        if(head==null){
            head=tail=newNode;
            return ;
        }

        //Step2-> newNode ka next point to previous head ,in this newNode store
        //the reference address of previous node.
        newNode.next = head;

        //step3 -> newNode becomes my new head
        head = newNode;//link
    }

    //2.addlast()-> adding node at last
    public void addLast(int data){
        //step1 -> create new node
        Node newNode = new Node(data);
        size++;
        //if my head is null means no node then
        if(head==null){
            head=tail=newNode;
            return ;
        }

        //Step2-> newNode ka next point to previous tail ,in this newNode store
        //the reference address of previous node.
        tail.next = newNode;

        //step3 -> newNode becomes my new tail
        tail = newNode;//link
    }

    //3. add Node in the middle
    //TC-O(n) -> BECAUSE IT NEED TO FIND THE INDEX
    //for linking node it take O(1)
      public void addMiddle(int indx,int data){
        //spacial condition if no node so we create our firstNode
        if(indx == 0){
            addFirst(data);
            return ;
        }

        //create a new node
        Node newNode = new Node(data);
        size++;
        //TEMP NODE
        Node temp = head;
        //iterate on each index
        int i=0;
        while (i < indx-1) {
            temp = temp.next;
            i++;
        }

        //if we are on indx-1 (we gor prev node)
        newNode.next = temp.next;
        temp.next = newNode;
    }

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
    public static void main(String[] args) {
        head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = head;

        System.out.println(isCycle());
        
    }
}
