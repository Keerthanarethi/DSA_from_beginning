package Arrays.TwoSum;

import java.util.*;

public class better {
    public static boolean TwoSum(int[] arr, int n, int target){
        Arrays.sort(arr);
        int left = 0, right=n-1;
        while(left < right){
            int sum = arr[left] + arr[right];
            if(sum == target){
                return true;
            }
            else if(sum < target){
                left++;
            }
            else{
                right--;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int target = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }   
        System.out.println(TwoSum(arr, n, target));
    }
}
// TC = O(n log n)
// SC = O(1)