package BinarySearch.floor_ceil;
import java.util.*;
public class brute {
    public static int[] getFloorAndCeil(int[] arr, int n, int target){
        int floor = -1;
        int ceil = -1;
        for(int i=0; i<n; i++){
            if(arr[i] <= target){
                floor = arr[i];
            }
            if(arr[i] >= target){
                if(ceil == -1 || arr[i] < ceil){
                    ceil = arr[i];
                }
            }
        }
        return new int[]{floor, ceil};
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int target = sc.nextInt();
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int[] result = getFloorAndCeil(arr, n, target);
        System.out.println(Arrays.toString(result));
    }
}
