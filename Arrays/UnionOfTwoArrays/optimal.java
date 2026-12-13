package Arrays.UnionOfTwoArrays;

import java.util.*;

public class optimal {
    public static ArrayList<Integer> findUnion(int[] a, int[] b, int n, int m){
        HashSet<Integer> st = new HashSet<>();
        for(int i=0; i<n; i++){
            st.add(a[i]);
        }
        for(int j=0; j<n; j++){
            st.add(b[j]);
        }
        ArrayList<Integer> res = new ArrayList<>();
        for(int it : st){
            res.add(it);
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

// TC = O(n + m)
// SC = O(n + m)