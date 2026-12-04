// Given an integer array nums and a non-negative integer k, rotate the array to the left by k steps.
// Example 1:
// Input: nums = [1, 2, 3, 4, 5, 6], k = 2
// Output: nums = [3, 4, 5, 6, 1, 2]
package Arrays.LeftRotateByK;
import java.util.*;
public class bruteforce {
    public static void leftRotate(int[] arr, int k){
        int n = arr.length;
        if(n == 0) return;
        k = k%n;
        int[] temp = new int[k];
        for(int i=0; i<k; i++){
            temp[i] = arr[i];
        }
        for(int i=k; i<n; i++){
            arr[i-k] = arr[i];
        }

        for(int i=0; i<k; i++){
            arr[n-k+i] = temp[i];
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        leftRotate(arr, k);
        System.out.println(Arrays.toString(arr));
    }
}

// TC = O(n)
// SC = O(k)