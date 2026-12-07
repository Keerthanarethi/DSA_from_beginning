// Input: a[] = [11, 1, 13, 21, 3, 7], b[] = [11, 3, 7, 1] 
// Output: true
// Explanation: All elements of b[] are present in a[] with at least the same frequency.
package Arrays.CheckIfAllElementsArePresentInAnotherArray;
import java.util.*;
public class NestedLoops {
    public static boolean isArrayPresent(int[] a, int[] b, int n, int m){
        for(int j=0; j<m; j++){
            boolean found = false;
            for(int i=0; i<n; i++){
                if(b[j] == a[i]){ // checking b[] elements present in a[]
                    found = true;
                }
            }
            if(!found){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] a = new int[n];

        for(int i=0; i<n; i++){
            a[i] = sc.nextInt();
        }
        int[] b = new int[m];
        for(int j=0; j<m; j++){
            b[j] = sc.nextInt();
        }
        System.out.println(isArrayPresent(a, b, n, m));
    }
}
// TC = O(m*n)
// SC = O(1)