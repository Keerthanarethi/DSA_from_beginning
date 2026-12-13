// Dutch National Flag Algorithm

package Arrays.sort_0_1_2_inArray;

import java.util.Arrays;
import java.util.Scanner;

public class optimal {
    public static void sort012(int[] arr, int n){
        int low=0, mid=0;
        int high=n-1;
        while(mid <= high){
            if(arr[mid] == 0){
                int temp = arr[low];
                arr[low] = arr[mid];
                arr[mid] = temp;
                low++;
                mid++;
            }
            else if(arr[mid] == 1){
                mid++;
            }
            else{
                int temp = arr[mid];
                arr[mid] = arr[high];
                arr[high] = temp;
                high--;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }   
        sort012(arr, n);
        System.out.println(Arrays.toString(arr));
    }
}
