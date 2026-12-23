package BinarySearch.single_element_in_sortedarray;
import java.util.*;
public class brute {
    public static int single(int[] arr, int n, int target){
        if(n == 1){
            return arr[0];
        }
        for(int i=0; i<n; i++){
            if(i == 0){
                if(arr[i] != arr[i - 1]){
                    return arr[i];
                }
            }
            else if(i == n-1){
                if(arr[i] != arr[i-1]){
                    return arr[i];
                }
            }
            else{
                if(arr[i]!= arr[i-1] && arr[i] != arr[i+1]){
                    return arr[i];
                }
            }
        }
        return -1;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int target = sc.nextInt();
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(single(arr, n, target));
    }
}
