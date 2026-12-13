package Arrays.mostFrequentInAnArray;

import java.util.*;

public class Hashing {
    public static int mostFreq(int[] arr, int n){
        HashMap<Integer, Integer> freq = new HashMap<>();
        for(int i=0; i<n; i++){
            freq.put(arr[i], freq.getOrDefault(arr[i], 0)+1);
        }
        int maxCount = 0, res = -1;
        for(var entry : freq.entrySet()){
            int val = entry.getKey(), cnt = entry.getValue();
            if(maxCount < cnt || (cnt == maxCount && res < val)){
                maxCount = cnt;
                res = val;
            }
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }   
        System.out.println(mostFreq(arr, n));
    }
}
// TC = O(n)
// SC = O(n)