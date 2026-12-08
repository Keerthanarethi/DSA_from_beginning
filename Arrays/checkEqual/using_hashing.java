import Arrays.checkEqual;
import java.util.*;
public class using_hashing{
    public static boolean check(int[] a, int[] b, int n, int m){
        if(n != m){
            return false;
        }
        HashMap<Integer, Integer> freq = new HashMap<>();
        for(int i=0; i<n; i++){
            freq.put(a[i], freq.getOrDefault(a[i], 0)+1);
        }
        for(int i=0; i<n; i++){
            if(!freq.containsKey(b[i])){
                return false;
            }
            if(freq.get(b[i]) == 0){
                return false;
            }
            freq.put(b[i], freq.get(b[i])-1);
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
        System.out.println(check(a, b, n, m));
    }
}
// TC = O(n)
// SC = O(n)