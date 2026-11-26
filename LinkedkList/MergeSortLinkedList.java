package LinkedkList;
// we will use merge sort algo to sort the linkedlist.
// we will perform 3 steps
// 1. Find mid Node 
// 2 divide in two parts left and right from mid.next
// 3.Merge sort algo to sort the ll.

import java.util.LinkedList;

public class MergeSortLinkedList {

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


    // find mid
    public Node getMid(Node head){
        Node slow = head;
        Node fast = head.next;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow ; //gives mid node
    }

    //merge both half left and right
    public Node merge(Node head1 , Node head2){
        Node mergeLL = new Node(-1);
        Node temp = mergeLL;
        while (head1 != null && head2 != null) {
            if(head1.data <= head2.data){
                temp.next = head1;
                head1 = head1.next;
                temp = temp.next;
            }else{
                temp.next = head2;
                head2 = head2.next;
                temp  = temp.next;
            }
        }

        // for single single ll
        while (head1 != null) {
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;
        }

        while (head2 != null) {
            temp.next = head2;
            head2 = head2.next;
            temp  = temp.next;
        }

        return mergeLL.next;
    }

    //merge sort
    public Node mergeSort(Node head){
        // BASE CASE
        if(head == null || head.next == null){
            return head;
        }

        //find mid
        Node mid = getMid(head);

        //left and right half
        Node rightHead = mid.next;
        mid.next = null;
        Node newLeft = mergeSort(head);
        Node newRight = mergeSort(rightHead);

        //merge
        return merge(newLeft,newRight);
    }

        //print() linkedlist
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
    
    public static void main(String[] args) {
        MergeSortLinkedList ll = new MergeSortLinkedList();

        ll.addFirst(1);
        ll.addFirst(2);
        ll.addFirst(3);
        ll.addFirst(4);
        ll.addFirst(5);

        ll.print();
        ll.head = ll.mergeSort(ll.head);
        ll.print();
    }
}
