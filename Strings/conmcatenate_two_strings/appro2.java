package Strings.conmcatenate_two_strings;

import java.util.Scanner;

public class appro2 {
    public static String con(String s1, String s2){
        StringBuilder sb = new StringBuilder();
        for(char c : s1.toCharArray()){
            sb.append(c);
        }
        for(char c : s2.toCharArray()){
            sb.append(c);
        }
        return sb.toString();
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