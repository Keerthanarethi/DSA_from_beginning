package BinarySearch.floor_ceil;

import java.util.Arrays;
import java.util.Scanner;

public class optimal {
    public static int[] getFloorAndCeil(int[] arr, int n, int target){
        int low = 0;
        int high = n-1;
        int floor = -1;
        int ceil = -1;
        while(low <= high){
            int mid = low + (high - low)/2;
            if(arr[mid] == target){
                floor = arr[mid];
                ceil = arr[mid];
                break;
            }
            else if(arr[mid] < target){
                floor = arr[mid];
                low = mid + 1;
            }
            else{
                ceil = arr[mid];
                high = mid - 1;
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
