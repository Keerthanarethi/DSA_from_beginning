/* 
Input :  s = "abc"
Output :  "a", "ab", "abc", "b", "bc", "c"
Input :  s = "ab"
Output :  "a",  "ab",  "b"
Input :  s = "a"
Output :  "a"
*/
package Strings.allSubstrings;
import java.util.*;
public class appro1 {
    public static List<String> findSubstring(String s){
        List<String> res = new ArrayList<>();
        for(int i=0; i<s.length(); i++){
            for(int j=i; j<s.length(); j++){
                res.add(s.substring(i, j+1));
            }
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        List<String> res = findSubstring(s);
        for(String i : res){
            System.out.print(i + " ");
        }
    }
}
