package Arrays.Maximum_Subarray_Sum;
import java.util.*;
public class kadanes_algo {
    public static int maxsub(int[] arr, int n){
        int maxSum = Integer.MIN_VALUE;
        int sum = 0;
        for(int i=0; i<n; i++){
            sum += arr[i];
            maxSum = Math.max(maxSum, sum);
            if(sum < 0){
                sum = 0;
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
