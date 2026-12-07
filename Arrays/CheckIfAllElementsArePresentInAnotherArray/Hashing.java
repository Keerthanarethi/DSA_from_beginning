package Arrays.CheckIfAllElementsArePresentInAnotherArray;
import java.util.*;
public class Hashing {
    public static boolean isArrayPresent(int a[], int b[], int n, int m){
        HashMap<Integer, Integer> freq = new HashMap<>();
        for(int i=0; i<n; i++){
            freq.put(i, freq.getOrDefault(i, 0)+1);
        }
        for(int j=0; j<m; j++){
            if(freq.getOrDefault(j, 0) == 0){
                return false;
            }
            freq.put(j, freq.get(j) - 1);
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
// TC = O(m + n)
// SC = O(m)