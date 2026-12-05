/*Given an integer array nums, move all the 0's to the end of the array. The relative order of the other elements must remain the same.
This must be done in place, without making a copy of the array.
Example 1:
Input: nums = [0, 1, 4, 0, 5, 2]
Output: [1, 4, 5, 2, 0, 0]*/

package Arrays.MoveZeroesToEnd;
import java.util.*;
public class UsingArrayList{
    public static void moveZeroes(int[] arr, int n){
        ArrayList<Integer> temp = new ArrayList<>();
        for(int i=0; i<n; i++){
            if(arr[i] != 0){
                temp.add(arr[i]);
            }
        }
        for(int i=0; i<temp.size(); i++){
            arr[i] = temp.get(i);
        }
        for(int i=temp.size(); i<n; i++){
            arr[i] = 0;
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        moveZeroes(arr, n);
        System.out.println(Arrays.toString(arr));
    }
}
// TC = O(n)
// SC = O(n)