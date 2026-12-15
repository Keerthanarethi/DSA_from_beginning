/*Given a sorted array of integers nums with 0-based indexing, find the index of a specified target integer. If the target is found in the array, return its index. If the target is not found, return -1.
Example 1:
Input: nums = [-1,0,3,5,9,12], target = 9
Output: 4 */
package BinarySearch.search_x_in_sorted_array;
import java.util.*;
public class bruteforce {
    public static int search(int[] arr, int n, int target){
        for(int i=0; i<n; i++){
            if(arr[i] == target){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int target = sc.nextInt();
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(search(arr, n, target));
    }
}

// TC = O(n)
// SC = O(1)