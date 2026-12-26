package Strings.rotateAString;

import java.util.Scanner;

public class method2 {
    public static String rotateString(String s, int d){
        int n = s.length();
        d = d%n;
        char[] temp = new char[n];
        for(int i=0; i<n-d; i++){
            temp[i] = s.charAt(d+i);
        }
        for(int i=0; i<d; i++){
            temp[n-d+i] = s.charAt(i);
        }
        return new String(temp);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int d = sc.nextInt();
        System.out.println(rotateString(s, d));
    }
}
