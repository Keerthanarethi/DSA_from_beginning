/*
Input: s = "abba"
Output: true
Explanation: s is a palindrome

Input: s = "abc" 
Output: false
Explanation: s is not a palindrome 
*/
package Strings.palindrome_string;

public class method1 {
    /* 
    public static boolean isPalindrome(String s){
        int left = 0;
        int right = s.length() - 1;
        while(left < right){
            if(s.charAt(left) != s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    // TC = O(n)
    // SC = O(1)

    */

   // or
    /* 
   StringBuilder sb = new StringBuilder(s);
   String a = sb.reverse().toString();
   return s.equals(a);
   */
  // TC = O(n)
  // SC = O(n)

}
