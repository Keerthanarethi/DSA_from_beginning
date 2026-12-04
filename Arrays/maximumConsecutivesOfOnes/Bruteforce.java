// Given a binary array **nums**, return the maximum number of consecutive 1s in the array.
// A binary array is an array that contains only 0s and 1s.
// ### Example 1:
// **Input**: nums = [1, 1, 0, 0, 1, 1, 1, 0]
// **Output**: 3
// ### Example 2:
// **Input**: nums = [0, 0, 0, 0, 0, 0, 0, 0]
// **Output**: 0
package Arrays.maximumConsecutivesOfOnes;

import java.util.*;

public class Bruteforce {
    public static int MCO(int[] arr, int n){
        int max = 0;
        for(int i=0; i<n; i++){
            int cnt = 0;
            for(int j=i; j<n; j++){
                if(arr[j] == 1){
                    cnt++;
                }
                else{
                    break;
                }
            }
            max = Math.max(max, cnt);
        }
        return max;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(MCO(arr, n));
        sc.close();
    }
}

// TC = O(n^2)
// SC = O(1)