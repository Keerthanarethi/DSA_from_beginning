package Arrays.countofarray;
import java.util.*;
public class approach2 {
    public static int count(int[] arr, int n){
        int cnt = 0;
        int i=0;
        while(i<n){
            if(arr[i] % 2 != 0){
                cnt ++;
            }
            i++;
        }
        return cnt;
    }
}
