package Arrays.mostFrequentInAnArray;

import java.util.*;
public class betterApproach {
    public static int mostFreq(int[] arr, int n){
        Arrays.sort(arr);
        int maxCount=0;
        int res = arr[0];
        int curCount = 1;
        for(int i=1; i<n; i++){
            if(arr[i] == arr[i-1]){
                curCount++;
            }
            else{
                curCount = 1;
            }
            if(curCount > maxCount || (curCount == maxCount && arr[i] > res)){
                maxCount = curCount;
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
// TC = O(n log n)
// SC = O(1)