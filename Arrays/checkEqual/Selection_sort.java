package Arrays.checkEqual;
import java.util.*;
public class Selection_sort {
    public static boolean check(int[] a, int[] b, int n, int m){
        if(n != m){
            return false;
        }
        for(int i=0; i<n-1; i++){
            int min = i;
            for(int j=i+1; j<n; j++){
                if(a[j] < a[min]){
                    min = j;
                }
            }
            int temp = a[i];
            a[i] = a[min];
            a[min] = temp;
        }
        for(int i=0; i<m-1; i++){
            int min = i;
            for(int j=i+1; j<m; j++){
                if(b[j] < b[min]){
                    min = j;
                }
            }
            int temp = b[i];
            b[i] = b[min];
            b[min] = temp;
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