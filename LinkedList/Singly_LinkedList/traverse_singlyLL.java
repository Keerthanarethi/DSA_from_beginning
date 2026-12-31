package Singly_LinkedList;
import java.util.*;

public class traverse_singlyLL {
    static class Node{
        int data;
        Node next;
        Node(int new_data){
            this.data = new_data;
            this.next = null;
        }
    }
    public static void traverseList(Node head){
        while(head != null){
            System.out.print(head.data);
            if(head.next != null){
                System.out.print(" -> ");
            }
            head = head.next;
        }
        System.out.println();
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of nodes: ");
        int n = sc.nextInt();
        Node head = null;
        Node tail = null;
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
        traverseList(head);
        sc.close();
    }
}
