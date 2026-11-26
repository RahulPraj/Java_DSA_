LINKED LIST - INTRODUCTION
==========================

1. WHAT IS A LINKED LIST?
-------------------------
- A Linked List is a linear data structure.
- It stores elements in separate objects called Nodes.
- These nodes are connected to each other using references.
- The connection between nodes forms a chain.
- Unlike an array, linked-list nodes do not need to be stored next to
  each other in memory.

2. WHAT IS A NODE?
------------------
- A Node is a single element of a Linked List.
- Every node stores two things:

  1. data:
     - Stores the actual value or information.
     - Example: 10, 20, 30, or any other object.

  2. next:
     - Stores a reference to the next Node object.
     - It connects the current node to the next node.
     - In Java, this is a reference variable, not a direct pointer.

3. HOW ARE NODES CONNECTED?
---------------------------
Example:

    head
      |
      v
   [10 | next] ---> [20 | next] ---> [30 | null]

- The first node contains data 10 and refers to the second node.
- The second node contains data 20 and refers to the third node.
- The third node contains data 30.
- The last node stores null in its next variable because there is
  no node after it.
- null means that the reference does not point to any object.

4. WHAT IS A REFERENCE VARIABLE?
--------------------------------
- A reference variable stores a reference to an object.
- It allows us to access that object.
- For example:

      Node next;

  Here, next is a reference variable that can refer to another Node
  object.
- It does not store the complete next Node inside the current Node.
  It stores a reference to that Node object.

5. NODE CLASS - BLUEPRINT
-------------------------
- Before creating Node objects, we define a class named Node.
- The Node class acts as a blueprint or template.
- It describes what every Node object should contain:
    - an int data variable
    - a Node next reference variable
- We can create many Node objects from this one class.

6. EXAMPLE: CREATING A SINGLE NODE
----------------------------------

    class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

Explanation:
- class Node: defines the structure of a Node.
- int data: stores the value in the node.
- Node next: stores a reference to the next Node.
- Node(int data): constructor called when a Node object is created.
- this.data = data: stores the received value in the current object.
- this.next = null: initially, the node is not connected to another
  node, so next is set to null.

Create one Node object:

    Node first = new Node(10);

- A new Node object is created.
- Its data is 10.
- Its next reference is null.

7. CONNECTING MULTIPLE NODES
----------------------------

    Node first = new Node(10);
    Node second = new Node(20);
    Node third = new Node(30);

    first.next = second;
    second.next = third;

Now the linked list looks like:

    first
      |
      v
   [10 | o] ---> [20 | o] ---> [30 | null]
                 second        third

- first.next refers to the second Node object.
- second.next refers to the third Node object.
- third.next is null because it is the last node.

8. WHAT IS HEAD?
----------------
- head is a reference variable that points to the first node of
  the linked list.
- We use head to access and traverse the complete linked list.
- If head is null, the linked list is empty.

9. IMPORTANT POINTS TO REMEMBER
-------------------------------
- Linked List is a linear data structure.
- Elements are stored in separate objects called Nodes.
- Each Node contains data and a next reference.
- The next reference connects one node to another.
- The last node points to null.
- A Node class is the blueprint used to create Node objects.
- We can create multiple Node objects using the same Node class.
- In Java, we work with object references; Java does not expose
  direct pointer manipulation.

10. SIMPLE COMPARISON: ARRAY VS LINKED LIST
-------------------------------------------
- Array:
    - Elements are stored in a fixed-size sequence.
    - Elements are accessed using indexes.
    - Array elements are stored contiguously in typical Java arrays.

- Linked List:
    - Nodes are connected using references.
    - Each node stores data and a reference to the next node.
    - Nodes do not need to be next to each other in memory.
    - To reach a node, we usually follow the references from the head.





END OF NOTES
============
