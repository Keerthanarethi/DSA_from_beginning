package Arrays.rearrangeElementsBySign;
import java.util.*;
public class approach1 {
    public static int[] rearrangeElementsBySign(int[] arr, int n){
        int[] pos = new int[n/2];
        int[] neg = new int[n/2];
        int pve = 0, nve = 0;
        for(int i=0; i<n; i++){
            if(arr[i] > 0){
                pos[pve++] = arr[i];
            }
            else{
                neg[nve++] = arr[i];
            }
        }
        int[] result = new int[n];
        for(int i=0; i<n/2; i++){
            result[2*i] = pos[i];
            result[2*i+1] = neg[i];
        }
        return result;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(rearrangeElementsBySign(arr, n)));
    }
}

// TC = O(n)
// SC = O(n)