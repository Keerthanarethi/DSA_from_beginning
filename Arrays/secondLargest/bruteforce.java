package Arrays.secondLargest;
import java.util.*;
public class bruteforce {
    public static int sl(int[] arr, int n){
        if(n < 2) return -1;
        Arrays.sort(arr);
        int largest = arr[n - 1];
        for(int i = n-2; i>=0; i--){
            if(arr[i] < largest){
                return arr[i];
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }   
        System.out.println(sl(arr, n));
    }
}
// TC = O(n log n)