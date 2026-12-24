/*Given a string s and a character c, the task is to remove all occurrences of the given character from the string.

Examples: 

Input: s = "geeksforgeeks", c = 'e'
Output: "gksforgks"
Explanation: All four occurrences of 'e' are removed from the string.

Input: s = "geeksforgeeks", c = 'g'
Output: "eeksforeeks"
Explanation: Both occurrences of 'g' are removed from the string.
*/
package Strings.removeAllOccurrences;
import java.util.*;
public class appro1 {
    public static void remChar(StringBuilder s, char ch){
        int j = 0;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) != ch){
                s.setCharAt(j, s.charAt(i));
                j++;
            }
        }
        s.setLength(j);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        char ch = sc.next().charAt(0);
        StringBuilder sb = new StringBuilder(s);
        remChar(sb, ch);
        System.out.println(sb);
    }
}

// TC = O(n)
// SC = O(1)