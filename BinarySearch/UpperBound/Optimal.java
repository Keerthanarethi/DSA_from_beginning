package BinarySearch.UpperBound;

import java.util.Scanner;

public class Optimal {
    public static void Upper(int[] arr, int n, int target){
        int low=0;
        int high = n-1;
        int ans = n;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(arr[mid] > target){
                ans = mid;
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        System.out.println(ans);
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

// TC = O(log n)
// SC = O(1)