// Input: a[] = [1, 2, 5, 4, 0], b[] = [2, 4, 5, 0, 1]
// Output: true

package Arrays.checkEqual;
import java.util.*;
public class Bubble_sorting{
    public static boolean check(int[] a, int[] b, int n, int m){
        // using Bubble Sort
        if(n!=m){
            return false;
        }
        for(int i=0; i<n-1; i++){
            for(int j=0; j<n-i-1; j++){
                if(a[j] > a[j+1]){
                    int temp = a[j];
                    a[j] = a[j+1];
                    a[j+1] = temp;
                }
            }
        }
        for(int i=0; i<m-1; i++){
            for(int j=0; j<m-i-1; j++){
                if(b[j] > b[j+1]){
                    int temp = b[j];
                    b[j] = b[j+1];
                    b[j+1] = temp;
                }
            }
        }
        for(int i=0; i<n; i++){
            if(a[i] != b[i]){
                return false;
            }
        }
        return true;

        // TC = O(n^2)
        // SC = O(1)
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
        System.out.println(check(a, b, n, m));
    }
}
// TC = O(n^2)
// SC = O(1)