package LinkedkList;



public class BasicLinkedList {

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

    //remove()
    // 1.removeFirst
    public int removeFirst(){

        //special case
        if(size==0){
            System.out.println("ll is empty");
            return Integer.MIN_VALUE;
        }else if(size==1){
            int val = head.data;
            head = tail = null;
            size=0;
            return val;
        }

        //remove value
        int val = head.data;
        head = head.next;
        size--;
        return val;

    }

    //2. remove last()
    public int removeLast(){
        //special case
        if(size==0){
            System.out.println("ll is empty");
            return Integer.MIN_VALUE;
        }else if(size==1){
            int val = head.data;
            head = tail = null;
            size=0;
            return val;
        }

        //logic to remvoe
        // prev: i = size-2
        Node prev = head;
        for(int i = 0;i<size-2;i++){
            prev = prev.next;
        }

        //it reach to previous value of tail
        int val = prev.next.data;
        prev.next = null;
        tail = prev;
        size--;
        return val;
    }
    
    //search()
    // 1.iterative search using loop
    //TC-O(n)
    public int itrSearch(int key){
        //temp Node
        Node temp= head;
        int i=0;
        while (temp != null) {
            if(temp.data == key){
                return i;
            }

            temp = temp.next;
            i++;
            
        }
        return -1;
    }

    //2.recursive search
    //helper function work for recursion
    //TC-O(n)
    //SC-O(n)
    public int helper(Node head, int key){
        if(head == null){
            return -1;
        }

        if(head.data == key){
            return 0;
        }
        int idx = helper(head.next, key);
        if(idx == -1){
            return -1;
        }
        return idx+1;
    }
    public int recSearch(int key){
        return helper(head, key);
    }

    // 3.remove Node from nth position (Important)
    public void nthRemove(int n){
        //calculate size of LL
        int sz = 0;
        Node temp = head;
        while (temp != null) {
            temp = temp.next;
            sz++;
        }

        //nth element hi head hai
        //deleting head
        if(n == sz){
            head = head.next; //remove first operation
            return ;
        }
        //remove Node
        //sz=n
        int i=1;
        int iToFind = sz-n;
        Node prev = head;
        while (i < iToFind) {
            prev = prev.next;
            i++;
        }

        prev.next = prev.next.next;
        return ;


    }
    
    //reverse a LinkedList
    // remeber the steps
    public void reverse(){
        //taking variables
        Node prev = null;
        Node curr = tail = head;
        Node next;

        //looping
        while (curr != null) {
            //4 steps 
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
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

   //LinkedList is palindrom or not
   //step1 -> find middle Node with the help of slow and fast technique
   public Node findmidNode(Node head){
        Node slow = head;
        Node fast = head;

        //condition to traverse slow and fast
        while (fast != null && fast.next != null) {
            slow = slow.next; //+1 
            fast = fast.next.next; //+2

        }
        return slow; //slow is my midNode
   }
   
   //check node is palindrom or not func
   public boolean isPalindrom(){
    //base case
    if(head ==  null || head.next == null){
        return true;
    }

    //step 1 find midNode
    Node mid = findmidNode(head);

    //step 2 reverse half after midNode
    Node prev = null;
    Node curr = mid;
    Node next;
    while (curr != null) {
        next = curr.next;
        curr.next = prev;
        prev = curr;
        curr = next;
    }

    //step 3 compare left and right half
    Node right = prev; //right half ka head
    Node left = head;

    while (right != null) {
        if(left.data != right.data){
            return  false;
        }else{
             left = left.next;
            right = right.next;
           
        }
    }
    return true;

   }

   
   
    public static void main(String[] args) {
        // creating object of linkedlist
        BasicLinkedList ll = new BasicLinkedList();
        // ll.print();
        // ll.addFirst(2);
        // // ll.print();
        // ll.addFirst(1);
        // // ll.print();
        // ll.addLast(4);
        // // ll.print();
        // ll.addLast(5);
        // // ll.print();
        // ll.addMiddle(2, 3);
        // ll.print();
        // System.out.println("size of linkedlist:"+ll.size);
        // System.out.println(ll.removeFirst());
        // ll.print();
        // System.out.println(ll.removeLast());
        // ll.print();
        // System.out.println(ll.itrSearch(2));
        // System.out.println(ll.recSearch(2));
        // ll.reverse();
        // ll.print();

        //delete from nth node
        // ll.nthRemove(3);
        // ll.print();

        // node for palindrom
        ll.addLast(1);
        ll.addLast(2);
        ll.addLast(2);
        ll.addLast(1);
        ll.print();

        System.out.println(ll.isPalindrom());
        
        

    }
    
}
