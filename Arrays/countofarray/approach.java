// count of odd elements

package Arrays.countofarray;
import java.util.*;
public class approach{
    public static int count(int[] arr, int n){
        int cnt = 0;
        for(int i=0; i<n; i++){
            for(int j=i; j<=i; j++){
                if(arr[i]%2 != 0){
                    cnt++;
                }
            }
        }
        return cnt;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(count(arr, n));
    }
}

//Time Complexity = O(n)
//Space Complexity = O(1)