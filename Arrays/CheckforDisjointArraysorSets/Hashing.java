package Arrays.CheckforDisjointArraysorSets;
import java.util.*;
public class Hashing {
    public static boolean areDisjoint(int[] a, int[] b, int n, int m){
        HashSet<Integer> st = new HashSet<>();
        for(int ele : a){
            st.add(ele);
        }
        for(int e : b){
            if(st.contains(e)){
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
        System.out.println(areDisjoint(a, b, n, m));
    }
}

// TC = O(n+m)
// SC = O(n)