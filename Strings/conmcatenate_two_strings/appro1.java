/*String concatenation is the process of joining two strings end-to-end to form a single string.
Examples
Input: s1 = "Hello", s2 = "World"
Output: "HelloWorld"
Explanation: Joining "Hello" and "World" results in "HelloWorld".
Input: s1 = "Good", s2 = "Morning"
Output: "GoodMorning"
Explanation: Joining "Good" and "Morning" results in "GoodMorning" */

package Strings.conmcatenate_two_strings;
import java.util.*;
public class appro1 {
    public static String con(String s1, String s2){
        String res = s1 + s2;
        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        System.out.println(con(s1, s2));
    }
}

// TC = O(n + m)
// SC = O(n + m)