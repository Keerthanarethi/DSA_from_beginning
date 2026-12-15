package BinarySearch.first_and_last;
import java.util.*;
public class optimal {
    public static int first(int[] arr, int n, int target){
        int low = 0;
        int high = n - 1;
        int ans = -1;
        while(low <= high){
            int mid = low + (high - low)/2;
            if(arr[mid] == target){
                ans = mid;
                high = mid - 1;
            }
            else if(arr[mid] < target){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return ans;
    }
    public static int last(int[] arr, int n, int target){
        int low = 0;
        int high = n-1;
        int ans = -1;
        while(low <= high){
            int mid = low + (high - low)/2;
            if(arr[mid] == target){
                ans = mid;
                low = mid + 1;
            }
            else if(arr[mid]>target){
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }
        return ans;
    }
    public static int[] search(int[] arr, int n, int target){
        int f = first(arr, n, target);
        if(f == -1){
            return new int[]{-1, -1};
        }
        int l = last(arr, n, target);
        return new int[]{f, l};
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int target = sc.nextInt();
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int[] result = search(arr, n, target);
        System.out.println(Arrays.toString(result));
    }
}
// TC = O(log n)
// SC = O(1)