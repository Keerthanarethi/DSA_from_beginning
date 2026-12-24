/*Given a character ch and a string s, the task is to find the index of the first occurrence of the character in the string. If the character is not present in the string, return -1.
Examples:
Input: s = "geeksforgeeks", ch = 'k'
Output: 3
Explanation: The character 'k' is present at index 3 and 11 in "geeksforgeeks", but it first appears at index 3.
Input: s = "geeksforgeeks", ch = 'z'
Output: -1
Explanation: The character 'z' is not present in "geeksforgeeks".*/
package Strings.searchACharacter;
import java.util.Scanner;
public class appro1 {
    public static int findChar(String s, char ch){
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) == ch){
                return i;
            }
        }
        return -1; 
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        char ch = sc.next().charAt(0);
        System.out.println(findChar(s, ch));
    }
}

// TC = O(n)
// SC = O(1)