package Arrays.maxDistanceBetweenTwoOccurrences;

import java.util.*;


public class HashMapapproach {
    public static int maxDistance(int[] arr, int n){
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        int res = 0;
        for(int i=0; i<n; i++){
            if(!map.containsKey(arr[i])){
                map.put(arr[i], i);
            }
            else{
                res = Math.max(res, i-map.get(arr[i]));
            }
        }
        return res;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(maxDistance(arr, n));
        sc.close();
    }
}
// TC = O(n)
// SC = O(n)