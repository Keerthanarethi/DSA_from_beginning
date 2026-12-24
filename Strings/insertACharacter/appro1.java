/*Given a string s, a character c and an integer position pos, the task is to insert the character c into the string s at the specified position pos.

Examples:

Input: s = "Geeks", c = 'A', pos = 3
Output: GeeAks

Input: s = "HelloWorld", c = '!', pos = 5
Output: Hello!World */
package Strings.insertACharacter;

import java.util.Scanner;

public class appro1 {
    public static String insertChar(StringBuilder sb, char c, int pos){
        sb.insert(pos, c);
        return sb.toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int a = sc.nextInt();
        char c = sc.next().charAt(0);
        StringBuilder sb = new StringBuilder(s);
        System.out.println(insertChar(sb, c, a));
    }
}
