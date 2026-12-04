package Arrays.secondLargest;
import java.util.*;
public class optimal {
    public static int sl(int[] arr, int n){
        boolean found = false;
        int largest = arr[0];
        int second = Integer.MIN_VALUE;
        for(int i=1; i<n; i++){
            if(arr[i] > largest){
                second = largest;
                largest = arr[i];
                found = true;
            }
            else if(arr[i] < largest && (!found || arr[i]>second)){
                second = arr[i];
                found = true;
            }
        }
        return found ? second : -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }   
        System.out.println(sl(arr, n));
    }
}

// TC = O(n)
// SC = O(1)