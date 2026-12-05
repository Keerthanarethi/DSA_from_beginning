package Arrays.rearrangeElementsBySign;

import java.util.*;

public class approach2 {
    public static int[] rearrangeElementsBySign(int[] arr, int n){
        int[] result = new int[n];
        int pos = 0;
        int neg = 1;
        for(int i=0; i<n; i++){
            if(arr[i] > 0){
                result[pos] = arr[i];
                pos += 2;
            }
            else{
                result[neg] = arr[i];
                neg += 2;
            }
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
