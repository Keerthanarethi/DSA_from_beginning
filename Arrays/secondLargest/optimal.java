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



        /*if (nums.length < 2) return -1;

        int largest = nums[0];
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > largest) {
                secondLargest = largest;
                largest = nums[i];
            }
            else if (nums[i] < largest && nums[i] > secondLargest) {
                secondLargest = nums[i];
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            return -1;
        }

        return secondLargest; */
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