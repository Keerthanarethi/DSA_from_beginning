/*Input: s = "00100101"
Output: 3
Explanation: Valid substrings are "1001", "100101", and "101", all starting and ending with '1'.

Input: s = "1001"
Output: 1
Explanation: Only one valid substring: "1001", which starts and ends with '1'.

Input: s = "111"
Output: 3
Explanation: Valid substrings are "11" (first and second), "11" (second and third), and "111" (entire string).*/
package Strings.substring_with_corner_1s;
import java.util.*;
public class appro1 {
    public static int binarySubstring(String s){
        int count = 0;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) == '1'){
                for(int j=i+1; j<s.length(); j++){
                    if(s.charAt(j) == '1'){
                        count++;
                    }
                }
            }
        }
        return count;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(binarySubstring(s));
    }
}
