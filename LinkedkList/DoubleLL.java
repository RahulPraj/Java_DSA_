package LinkedkList;


/*
DOUBLY LINKED LIST (DLL)

WHAT IS A DOUBLY LINKED LIST?

A Doubly Linked List is a type of linked list
in which each node contains 3 things:

1. data  -> Stores the value of the node.
2. next  -> Stores the address of the next node.
3. prev  -> Stores the address of the previous node.

In a Doubly Linked List, we can move in both directions:
- Forward direction (using next pointer).
- Backward direction (using prev pointer).


STRUCTURE OF A NODE:

Node {
    int data;
    Node next;
    Node prev;
}

Here:
- data stores the actual value.
- next points to the next node.
- prev points to the previous node.


HOW IS IT DIFFERENT FROM A SINGLY LINKED LIST?

Singly Linked List (SLL):
- Each node contains only data and next.
- We can traverse only in the forward direction.
- To travel backward, we generally need to reverse
  the links or use another approach.

Doubly Linked List (DLL):
- Each node contains data, next and prev.
- We can traverse in both forward and backward directions.
- We do not need to reverse the linked list just to
  traverse it in the backward direction because
  every node already maintains a prev pointer.


EXAMPLE:

Doubly Linked List:

NULL <- 10 <-> 20 <-> 30 <-> 40 -> NULL

Forward Traversal:
10 -> 20 -> 30 -> 40

Backward Traversal:
40 -> 30 -> 20 -> 10

We can easily move backward using the prev pointer.


ADVANTAGES OF DOUBLY LINKED LIST:

1. We can traverse in both directions.
2. Backward traversal is easy using prev.
3. Deleting a node is easier when we already have
   its reference, because we can access both
   previous and next nodes.


DISADVANTAGE:

- It requires extra memory to store the prev pointer
  in every node compared to a Singly Linked List.
*/


public class DoubleLL {

    public class Node {
        int data;
        Node next;
        Node prev;

        public Node(int data){
            this.data = data;
            this.next = null;
            this.prev = null;
        }
        
    }
    
    // define head , tail and size
    public static Node head;
    public static Node tail;
    public static int size;


    // add first
    public  void addFirst(int data){

        //create new node
        Node newNode = new Node(data);
        size++;
        //base case
        if(head == null){
            head = tail = newNode;
            return ;
        }

        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    //add last
    public void addLast(int data){
        Node newNode = new Node(data);
        size++;
        if(head == null){
            head = tail = newNode;
            return;

        }

        //new node add
         tail.next = newNode;
         newNode.next = null;
         newNode.prev = tail;
         tail = newNode;

    }


    // remove 
    public int removeFirst(){
        //check node 
        if(head == null){
            System.out.println("Dll is empty");
            return Integer.MIN_VALUE;
        }

        //if size is 1
        if(size == 1){
            int val = head.data;
            head = tail = null;
            size--;
            return val;
        }

        //if node exists
        int val = head.data;
        head = head.next;
        head.prev = null;
        size--;
        return val;
    }

    //remove last
    public int removeLast(){
        //check node 
        if(head == null){
            System.out.println("Dll is empty");
            return Integer.MIN_VALUE;
        }

        //if size is 1
        if(size == 1){
            int val = head.data;
            head = tail = null;
            size--;
            return val;
        }

        //remove last
        int val = tail.data;
        tail = tail.prev;
        tail.next = null;
        size--;
        return val;
    }

    //reverse dll 
    public void reverse(){
        Node curr = head;
        Node prev = null;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            curr.prev = next;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    //print node
    public void  print(){
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data+"<->" );
            temp = temp.next;
            
        }
        System.out.println("null");
    }


    public static void main(String[] args) {
        DoubleLL dll = new DoubleLL();
        dll.addFirst(3);
        dll.addFirst(2);
        dll.addFirst(1);

        //add last
        dll.addLast(4);

        dll.print();
        // System.out.println(dll.size);

        // dll.removeFirst();
        // dll.print();
        // System.out.println(dll.size);

        // dll.removeLast();
        // dll.print();
        // System.out.println(dll.size);

        //reverse
        dll.reverse();
        dll.print();

    }
}
