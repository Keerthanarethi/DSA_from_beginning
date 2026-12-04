package Arrays.leftRotateArrayByOne;

import java.util.Arrays;
import java.util.Scanner;

public class Optimal {
    public static void rotateArray(int[] arr, int n){
        if(n<=1) return;
        int first = arr[0];
        for(int i=1; i<n; i++){
            arr[i-1] = arr[i];
        }
        arr[n - 1] = first;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        rotateArray(arr, n);
        System.out.println(Arrays.toString(arr));
    }
}

// TC = O(n)
// SC = O(1)