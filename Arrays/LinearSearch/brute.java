package Arrays.LinearSearch;
import java.util.*;
public class brute {
    public static int lin(int[] arr, int target){
        /*for(int i=0; i<arr.length; i++){
            if(arr[i] == target){
                return i;
            }
        }
        return -1;*/

        int i=0;
        while(i < arr.length){
            if(arr[i] == target){
                return i;
            }
            i++;
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int target = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }   
        System.out.println(lin(arr, target));
    }
}

// TC = O(N)
// SC = O(1)