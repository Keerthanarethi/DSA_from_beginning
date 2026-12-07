//Input: a[] = [12, 34, 11, 9, 3], b[] = [2, 1, 3, 5] 
// Output: False
// Explanation: 3 is common in both the arrays.

// Input: a[] = [12, 34, 11, 9, 3], b[] = [7, 2, 1, 5] 
// Output: True 
package Arrays.CheckforDisjointArraysorSets;
import java.util.*;
public class nestedloops {
    public static boolean areDisjoint(int[] a, int[] b, int n, int m){
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(a[i] == b[j]){
                    return false;
                }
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
        System.out.println(areDisjoint(a, b, n, m));
    }
}
// TC = O(n*m)
// SC = O(1)