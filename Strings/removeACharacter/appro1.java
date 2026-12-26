/*Given a string and a position (0-based indexing), remove the character at the given position.

Examples: 

Input : s = "abcde",  pos = 1
Output : s = "acde"

Input : s = "a",  pos = 0
Output : s = "" */
package Strings.removeACharacter;

import java.util.Scanner;

public class appro1 {
    public static String rem(StringBuilder sb, int pos){
        sb.deleteCharAt(pos);
        return sb.toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int pos = sc.nextInt();
        StringBuilder sb = new StringBuilder(s);
        System.out.println(rem(sb, pos));
    }
}

// TC = O(n)
// SC = O(1)