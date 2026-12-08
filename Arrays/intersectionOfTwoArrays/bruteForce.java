package Arrays.intersectionOfTwoArrays;
import java.util.*;
public class bruteForce {
    public static ArrayList<Integer> intersect(int[] a, int[] b, int n, int m){
        ArrayList<Integer> res = new ArrayList<>();
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(a[i] == b[j]){
                    if(!res.contains(b[j])){
                        res.add(a[i]);
                    }
                }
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
        System.out.println(intersect(a, b, n, m));
    }
}

// TC = O(n * n * min(n, m))
// SC = O(min(n, m))