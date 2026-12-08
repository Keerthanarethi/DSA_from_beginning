package Arrays.intersectionOfTwoArrays;

import java.util.*;

public class OptimalApproach1 {
    public static ArrayList<Integer> intersect(int[] a, int[] b, int n, int m){
        HashSet<Integer> as = new HashSet<>();
        for(int x : a){
            as.add(x);
        }
        HashSet<Integer> rs = new HashSet<>();
        ArrayList<Integer> res = new ArrayList<>();
        for(int x : b){
            if(as.contains(x) && !rs.contains(x)){
                rs.add(x);
                res.add(x);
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
// TC = O(n+m)
// SC = O(n)