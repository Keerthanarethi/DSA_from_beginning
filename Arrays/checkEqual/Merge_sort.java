import Arrays.checkEqual;
import java.util.*;
public class Merge_sort {
    public static void mergeSort(int[] arr, int low, int high){
        if(low < high){
            int mid = low + (high - low)/2;
            mergeSort(arr, low, mid);
            mergeSort(arr, mid+1, high);
            merge(arr, low, mid, high);
        }
    }
    public static void merge(int[] arr, int low, int mid, int high){
        int[] temp = new int[high - low + 1];
        int left = low;
        int right = mid + 1;
        int k = 0;

        while(left <= mid && right <= high){
            if(arr[left] <= arr[right]){
                temp[k] = arr[left];
                left++;
            }
            else{
                temp[k] = arr[right];
                right++;
            }
            k++;
        }
        while(left <= mid){
            temp[k] = arr[left];
            left++;
            k++;
        }
        while(right <= high){
            temp[k] = arr[right];
            right++;
            k++;
        }
        for(int i=low; i<=high; i++){
            arr[i] = temp[i - low];
        }
    }
    public static boolean check(int[] a, int[] b, int n, int m){
        if(n != m){
            return false;
        }
        mergeSort(a, 0, n-1);
        mergeSort(b, 0, m-1);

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

// TC = O(n log n)
// SC = O(n)