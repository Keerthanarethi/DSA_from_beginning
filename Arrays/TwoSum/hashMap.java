package Arrays.TwoSum;
import java.util.*;
public class hashMap {
    public static int[] TwoSum(int[] arr, int n, int target){
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<n; i++){
            int complement = target - arr[i];
            if(map.containsKey(complement)){
                return new int[]{map.get(complement), i};
            }
            map.put(arr[i], i);
        }
        return new int[]{-1, -1};
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int target = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }   
        System.out.println(Arrays.toString(TwoSum(arr, n, target)));
    }
}
