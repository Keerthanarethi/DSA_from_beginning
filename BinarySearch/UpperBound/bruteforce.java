package BinarySearch.UpperBound;

import java.util.Scanner;

public class bruteforce {
    public static void Upper(int[] arr, int n, int target){
        for(int i=0; i<n; i++){
            if(arr[i] >= target){
                System.out.println(i);
                break;
            }
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int target = sc.nextInt();
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        Upper(arr, n, target);
    }
}

// TC = O(n)
// SC = O(1)