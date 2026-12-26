/* 
Input: s = "GeeksforGeeks", d = 2
Output: "eksforGeeksGe"  
Explanation: After the first rotation, string s becomes "eeksforGeeksG" and after the second rotation, it becomes "eksforGeeksGe".

Input: s = "qwertyu", d = 2 
Output: "ertyuqw" 
Explanation: After the first rotation, string s becomes "wertyuq" and after the second rotation, it becomes "ertyuqw".
*/
package Strings.rotateAString;
import java.util.Scanner;
public class method1 {
    public static String rotateString(String s, int d){
        char[] charArray = s.toCharArray();
        int n = charArray.length;
        for(int i=0; i<d; i++){
            char first = charArray[0];
            for(int j=0; j<n-1; j++){
                charArray[j] = charArray[j+1];
            }
            charArray[n-1] = first;
        }
        return new String(charArray);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int d = sc.nextInt();
        System.out.println(rotateString(s, d));
    }
}
