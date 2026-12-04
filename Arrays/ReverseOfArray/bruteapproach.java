package Arrays.ReverseOfArray;
import java.util.*;
public class bruteapproach {
    public static int[] reve(int[] arr, int n){
        int temp[] =  new int[n];
        for(int i=0; i<n; i++){
            temp[i] = arr[n-i-1];
        }
        for(int i=0; i<n; i++){
            arr[i] = temp[i];
        }
        return arr;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(reve(arr, n)));
        sc.close();
    }
    
}
// TC = O(N)
// SC = O(N)