package LinkedkList;


/*
QUESTION:

Given a singly linked list of the form:

L1 -> L2 -> L3 -> L4 -> ... -> Ln

We have to rearrange the linked list into Zig-Zag
form without changing the values of the nodes.

The required order should be:

L1 -> Ln -> L2 -> Ln-1 -> L3 -> Ln-2 -> ...

In simple words:
Take the first node, then the last node,
then the second node, then the second-last node,
and continue this process until all nodes are arranged.


APPROACH:

We can solve this problem in 3 steps.

STEP 1: Find the Middle Node

- Use two pointers: slow and fast.
- Slow pointer moves one step at a time.
- Fast pointer moves two steps at a time.
- When fast reaches the end, slow will be at the middle.
- Now divide the linked list into two halves.

STEP 2: Reverse the Second Half

- Take the second half of the linked list.
- Reverse its direction so that the last node
  becomes the first node.
- Now we have two separate linked lists:
  
  First half:  1 -> 2 -> 3

  Second half: 5 -> 4

STEP 3: Alternate Merging

- Take one node from the first half.
- Then take one node from the reversed second half.
- Connect them alternately.
- Repeat this process until all nodes are connected.

- In this way, we get the required Zig-Zag linked list.


EXAMPLE:

Input:

1 -> 2 -> 3 -> 4 -> 5

STEP 1: Find the middle and divide the list.

First half:
1 -> 2 -> 3

Second half:
4 -> 5

STEP 2: Reverse the second half.

First half:
1 -> 2 -> 3

Reversed second half:
5 -> 4

STEP 3: Alternate merging.

- Take 1 from the first half.
- Take 5 from the second half.
- Take 2 from the first half.
- Take 4 from the second half.
- Take the remaining 3 from the first half.

OUTPUT:

1 -> 5 -> 2 -> 4 -> 3


COMPLEXITY ANALYSIS:

Time Complexity: O(n)
- Finding the middle takes O(n).
- Reversing the second half takes O(n).
- Merging both halves takes O(n).
- Overall time complexity is O(n).

Space Complexity: O(1)
- We use only pointers.
- No extra linked list or array is created.
*/


public class ZigZagLinkedList {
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
    public static int size;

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

public void print(){

        //base case
        if(head==null){
            System.out.println("ll is empty");
            return ;
        }
        //creating one temp vaiable node
        Node temp = head;
        while(temp != null){
            //print temp data
            System.out.print(temp.data+"-->");
            temp = temp.next;
        }
        System.out.println("null");

}

// zigZag code
public void zigZag(){
        //find mid
        Node slow = head;
        Node fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        Node mid = slow; //mid found

        //reverse 2nd half
        Node curr = mid.next;
        mid.next = null;
        Node prev = null;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        // ll ka left
        Node left = head;

        //ll ka 2nd half right
        Node right = prev;
        
        Node nextL, nextR;

        //alternate merge
        while (left != null && right != null) {
            nextL = left.next;
            left.next = right;
            nextR = right.next;
            right.next = nextL;

            //update
            left = nextL;
            right = nextR;
            
        }
    }

    public static void main(String[] args) {
        ZigZagLinkedList ll = new ZigZagLinkedList();

        ll.addLast(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.addLast(5);

       ll.print();
       ll.zigZag();
       ll.print();
    }
}
