/*Given an integer array arr[], find the element that appears most frequently. If multiple elements have the same highest frequency, return the largest among them.
Examples: 
Input : arr[] = [1, 3, 2, 1, 4, 1]
Output : 1
Explanation: 1 appears three times in array which is maximum frequency.

Input : arr[] = [10, 20, 10, 20, 30, 20, 20]
Output : 20 appears four times in array which is maximum frequency

Input: arr[] = [1, 2, 2, 4, 1]
Output: 2
*/
package Arrays.mostFrequentInAnArray;
import java.util.*;
public class bruteForce {
    public static int mostFreq(int[] arr, int n){
        int maxCount = 0;
        int res = 0;
        for(int i=0; i<n; i++){
            int count = 0;
            for(int j=0; j<n; j++){
                if(arr[i] == arr[j]){
                    count++;
                }
            }
            if(count>maxCount || (count == maxCount && arr[i] > res)){
                maxCount = count;
                res = arr[i];
            }
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }   
        System.out.println(mostFreq(arr, n));
    }
}

// TC = O(n^2)
// SC = O(1)