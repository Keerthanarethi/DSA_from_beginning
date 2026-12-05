package Arrays.findMissingNumber;
import java.util.*;
public class linearSearch {
    public static int linearSearch(int[] arr, int n){
        for(int i=0; i<=n; i++){
            boolean found = false;
            for(int j=0; j<n; j++){
                if(arr[j] == i){
                    found = true;
                    break;
                }
            }
            if(!found){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(linearSearch(arr, n));
    }
}
