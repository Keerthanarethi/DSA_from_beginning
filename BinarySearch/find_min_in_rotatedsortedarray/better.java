package BinarySearch.find_min_in_rotatedsortedarray;

import java.util.*;

public class better {
    /*
    public static int search(int[] arr, int n){
        for(int i=1; i<n; i++){
            if(arr[i] < arr[i-1]){
                return arr[i];
            }
        }
        return arr[0];
    }
    */

    public static int search(List<Integer> arr, int n){
        for(int i=1; i<arr.size(); i++){
            if(arr.get(i) < arr.get(i-1)){
                return arr.get(i);
            }
        }
        return arr.get(0);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        /*int target = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }*/
       List<Integer> arr = new ArrayList<>();
       for(int i=0; i<n; i++){
            arr.add(sc.nextInt());
       }
        System.out.println(search(arr, n));
    }
}

// TC = O(n)
// SC = O(1)