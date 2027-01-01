package Arrays.MajorityElement2;
import java.util.*;
public class method1 {
    
    public List<Integer> majority(int[] arr){
        HashMap<Integer, Integer> map = new HashMap<>();
        List<Integer> ans = new ArrayList<>();
        for(int num : arr){
            map.put(num, map.getOrDefault(num, 0)+1);
        }
        for(int key : map.keySet()){
            if(map.get(key) > arr.length/3){
                ans.add(key);
            }
        }
        return ans;
    }
}
