/*
A singly linked list is a fundamental data structure, 
it consists of nodes where each node contains a data field 
and a reference to the next node in the linked list. 
The next of the last node is null, indicating the end of the list. 
Linked Lists support efficient insertion and deletion operations.
*/

/*
Creating an Example Linked List of Size 3 to Understand Working.

Create the first node

Allocate memory for the first node and Store data in it.
Mark this node as head.
Create the second node

Allocate memory for the second node and Store data in it.
Link the first node’s next to this new node.
Create the third node

Allocate memory for the third node and Store data in it.
Link the second node’s next to this node.
Set its next to NULL to ensure that the next of the last is NULL.
*/

/*In a Linked List:
- next is a reference variable of type Node.
- temp.next accesses the reference stored in the next field of the node pointed to by temp.
*/
package Singly_LinkedList;
import java.util.*;
class Node{
    int data; // data is a variable that stores the actual value of the node.
    Node next; // Node is the data type.next is a reference variable.

    Node(int new_data){
        this.data = new_data;
        this.next = null;
    }
}
public class singly_LL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();
        Node head = null;
        Node temp = null;
        for(int i=0; i<n; i++){
            System.out.print("Enter data: ");
            int value = sc.nextInt();
            Node newNode = new Node(value);
            if(head == null){
                head = newNode;
                temp = newNode;
            }
            else{
                temp.next = newNode;
                temp = newNode;
            }
        }
        System.out.println("Linked List:");
        temp = head;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        sc.close();
    }
}
