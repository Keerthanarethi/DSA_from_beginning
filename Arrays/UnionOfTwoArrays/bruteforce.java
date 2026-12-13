/*Given two arrays a[] and b[], return the union of both arrays in any order.
The union of two arrays contains all distinct elements that are present in either array.
Examples:
Input : a[] = [1, 2, 3, 2, 1], b[] = [3, 2, 2, 3, 3, 2]
Output : [3, 2, 1]
Explanation: 3, 2 and 1 are the distinct elements present in either array.
Input : a[] = [1, 2, 3], b[] = [4, 5, 6]
Output : [1, 2, 3, 4, 5, 6]
Explanation: 1, 2, 3, 4, 5 and 6 are the elements present in either array.*/
package Arrays.UnionOfTwoArrays;
import java.util.*;
public class bruteforce {
    public static ArrayList<Integer> findUnion(int[] a, int[] b, int n, int m){
        ArrayList<Integer> res = new ArrayList<>();
        for(int i=0; i<n; i++){
            if(!res.contains(a[i])){
                res.add(a[i]);
            }
        }
        for(int j=0; j<m; j++){
            if(!res.contains(b[j])){
                res.add(b[j]);
            }
        }
        return res;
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
        System.out.println(findUnion(a, b, n, m));
    }
}

// TC = O((n+m)^2)
// SC = O(n+m)