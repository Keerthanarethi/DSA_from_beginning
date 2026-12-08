/*Given an array arr[], the task is to find the maximum distance between two occurrences of any element. If no element occurs twice, return 0.
Examples:  
Input: arr = [1, 1, 2, 2, 2, 1]
Output: 5
Explanation: distance for 1 is: 5-0 = 5, distance for 2 is: 4-2 = 2, So max distance is 5.
Input : arr[] = [3, 2, 1, 2, 1, 4, 5, 8, 6, 7, 4, 2]
Output: 10
Explanation : Max distance for 2 is 11-1 = 10, max distance for 1 is 4-2 = 2 and max distance for 4 is 10-5 = 5  
Input: arr[] = [1, 2, 3, 6, 5, 4]
Output: 0 */

package Arrays.maxDistanceBetweenTwoOccurrences;

import java.util.Scanner;

public class bruteForce {
    public static int maxDistance(int[] arr, int n){
        int res = 0;
        for(int i=0; i<n - 1; i++){
            for(int j=i+1; j<n; j++){
                if(arr[i] == arr[j]){
                    res = Math.max(res, j-i);
                }
            }
        }
        return res;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(maxDistance(arr, n));
        sc.close();
    }
}

// TC = O(n^2)
// SC = O(1)