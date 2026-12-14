/*Given an integer array nums, find the subarray with the largest sum and return the sum of the elements present in that subarray.
A subarray is a contiguous non-empty sequence of elements within an array.
Example 1:
Input: nums = [2, 3, 5, -2, 7, -4]
Output: 15
Example 2:
Input: nums = [-2, -3, -7, -2, -10, -4]
Output: -2
*/

package Arrays.Maximum_Subarray_Sum;
import java.util.*;
public class bruteforce {
    public static int maxsub(int[] arr, int n){
        int maxSum = Integer.MIN_VALUE;
        for(int i=0; i<n; i++){
            for(int j=i; j<n; j++){
                int sum = 0;
                for(int k=i; k<=j; k++){
                    sum +=arr[k];
                }
                maxSum = Math.max(maxSum, sum);
            }
        }
        return maxSum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }   
        System.out.println(maxsub(arr, n));
    }
}

// TC = O(n^3)
// SC = O(1)