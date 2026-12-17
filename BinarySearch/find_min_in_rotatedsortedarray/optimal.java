package BinarySearch.find_min_in_rotatedsortedarray;

import java.util.*;

public class optimal {
    public static int mini(List<Integer> arr, int n){
        int low = 0;
        int high = n - 1;
        int ans = Integer.MAX_VALUE;
        while(low <= high){
            int mid = low + (high - low)/2;
            int lowVal = arr.get(low);
            int midVal = arr.get(mid);
            int highVal = arr.get(high);
            if(low <= high){
                ans = Math.min(ans, lowVal);
                break;
            }
            if(lowVal <= midVal){
                ans = Math.min(ans, lowVal);
                low = mid+1;
            }
            else{
                ans = Math.min(ans, midVal);
                high = mid -1;
            }
        }
        return ans;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Integer> arr = new ArrayList<Integer>();
        for(int i=0; i<n; i++){
            arr.add(sc.nextInt());
        }
        System.out.println(mini(arr, n));
    }
}
