package Arrays.TwoSum;
import java.util.*;
public class HashSet {
    public static boolean TwoSum(int[] arr, int n, int target){
        HashSet<Integer> set = new HashSet<>();
        for(int i=0; i<n; i++){
            int complement = target - arr[i];
            if(set.contains(complement)){
                return true;
            }
            set.add(arr[i]);
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int target = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }   
        System.out.println(TwoSum(arr, n, target));
    }
}
