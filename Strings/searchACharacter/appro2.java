package Strings.searchACharacter;

import java.util.Scanner;

public class appro2 {
    public static int findChar(String s, char ch){
        int idx = s.indexOf(ch);
        return (idx != -1) ? idx : -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        char ch = sc.next().charAt(0);
        System.out.println(findChar(s, ch));
    }
}
