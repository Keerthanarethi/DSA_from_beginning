package Strings.palindrome_string;

import java.util.Scanner;

public class m2 {
    public static boolean palindrome(String s){
        int len = s.length();
        for(int i=0; i<len/2; i++){
            if(s.charAt(i) != s.charAt(len - i- 1)){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(palindrome(s));
    }
}
