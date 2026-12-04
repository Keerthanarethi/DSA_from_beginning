// Input: n=5, arr = [1,2,3,4,5]
// Output: 15

package Arrays.sumofarray;
import java.util.*;
public class SumOfArrayElements {
    public static int summ(int arr[], int n){
        int sum = 0;
        for(int i=0; i<n; i++){
            sum+=arr[i];
        }
        return sum;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(summ(arr, n));
        sc.close();
    }
}

// Time Complexity = O(n)
// Space Complexity = O(1)
