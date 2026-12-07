package Arrays.checkEqual;
import java.util.*;
public class Insertion_sort {
    public static boolean check(int[] a, int[] b, int n, int m){
        if(n != m){
            return false;
        }
        for(int i=1; i<n; i++){
            int key = a[i];
            int j = i-1;
            while(j>=0 && a[j] > key){
                a[j+1] = a[j];
                j--;
            }
            a[j+1] = key;
        }
        for(int i=1; i<m; i++){
            int key = b[i];
            int j = i-1;
            while(j>=0 && b[j] > key){
                b[j+1] = b[j];
                j--;
            }
            b[j+1] = key;
        }
        for(int i=0; i<n; i++){
            if(a[i] != b[i]){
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
        System.out.println(check(a, b, n, m));
    }
}
// TC = O(n^2)
// SC = O(1)