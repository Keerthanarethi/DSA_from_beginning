package Strings.removeACharacter;

import java.util.Scanner;

public class appro2 {
    public static String deleteChar(String s, int pos){
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<s.length(); i++){
            if(i != pos){
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int pos = sc.nextInt();
        System.out.println(deleteChar(s, pos));
    }
}

// TC = O(n)
// SC = O(n)