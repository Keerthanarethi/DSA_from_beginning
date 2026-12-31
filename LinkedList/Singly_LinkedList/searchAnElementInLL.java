package Singly_LinkedList;

public class searchAnElementInLL {
    // recursive approach
    /* 
    static boolean searchKey(Node head, int key){
        if(head == null){
            return false;
        }
        if(head.data == key){
            return true;
        }
        return searchKey(head.next, key);
    }
    */
   // iterative approach
   /* 
   static boolean searchKey(Node head, int key){
    Node curr = head;
    while(curr != null){
    if(curr.data == key){
        return true;
    }
    curr = curr.next;
    }
    return false;
   }
    */
}
