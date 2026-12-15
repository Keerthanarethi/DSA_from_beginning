/*Given a sorted array of nums and an integer x, write a program to find the lower bound of x.
The lower bound algorithm finds the first and smallest index in a sorted array where the value at that index is greater than or equal to a given key i.e. x.
If no such index is found, return the size of the array.
Example 1:
Input : nums= [1,2,2,3], x = 2
Output:1
Example 2:
Input : nums= [3,5,8,15,19], x = 9
Output: 3 */
package BinarySearch.LowerBound;

import java.util.*;

public class BruteForce {
    public static int lower(int[] arr, int n, int target){
        for(int i=0; i<n; i++){
            if(arr[i] >= target){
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
        System.out.println(lower(arr, n, target));
    }
}
// TC = O(n)
// SC = O(1)