/*Given an integer array nums sorted in non-decreasing order, 
remove all duplicates in-place so that each unique element appears only once.
Return the number of unique elements in the array. */
package Arrays.removeDuplicatesFromArray;
import java.util.*;
public class usingTwoPointers {
    public static int usingTwoPointers(int[] arr, int n){
        if(n == 0) return 0;
        int j = 0;
        for(int i=1; i<n; i++){
            if(arr[i] != arr[j]){
                j++;
                arr[j] = arr[i];
            }
        }
        return j+1;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(usingTwoPointers(arr, n));
    }
}
