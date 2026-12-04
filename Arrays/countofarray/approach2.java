package Arrays.countofarray;
import java.util.*;
public class approach2 {
    public static int count(int[] arr, int n){
        /*int cnt = 0;
        int i=0;
        while(i<n){
            if(arr[i] % 2 != 0){
                cnt ++;
            }
            i++;
        }
        return cnt;*/

        /*int count = 0;
        for(int i = 0; i < n; i++) {
            if(arr[i] % 2 != 0) {
                count++;
            }
        }
        return count;*/

        int count = 0;
        for(int num : arr) {
            if(num % 2 != 0) {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args){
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