package Singly_LinkedList;
import java.util.Scanner;
public class insertNodeAtFront {
    static class Node{
        int data;
        Node next;
        Node(int x){
            data = x;
            next = null;
        }
    }
    public static Node insertFront(Node head, int x){
        Node newNode = new Node(x);
        newNode.next = head;
        return newNode;
    }
    public static void printList(Node head){
        Node curr = head;
        while(curr != null){
            System.out.print(curr.data);
            if(curr.next != null){
                System.out.print(" -> ");
            }
            curr = curr.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of nodes: ");
        int n = sc.nextInt();
        Node head = null;
        Node tail = null;
        if(n>0){
            System.out.println("Enter " + n + " elements:");
            for(int i=0; i<n; i++){
                int val = sc.nextInt();
                Node newNode = new Node(val);
                if(head == null){
                    head = newNode;
                    tail = newNode;
                }
                else{
                    tail.next = newNode;
                    tail = newNode;
                }
            }
        }
        System.out.print("Enter the element to insert at front: ");
        int x = sc.nextInt();
        head = insertFront(head, x);
        System.out.print("Updated linked list: ");
        printList(head);
        sc.close();
    }
}
