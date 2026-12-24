/*Input: s = "GeeksforGeeks"
Output: "skeeGrofskeeG"

Input: s = "abdcfe"
Output: "efcdba"
*/
package Strings.reverseAString;
import java.util.*;
public class method1 {
    public static String reve(String s){
        StringBuilder sb = new StringBuilder();
        for(int i=s.length()-1; i>=0; i--){
            sb.append(s.charAt(i));
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(reve(s));
    }
}
