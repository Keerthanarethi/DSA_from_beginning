package Strings.check_for_same;
import java.util.Scanner;
public class appro2 {
    public static boolean areStringSame(String s1, String s2){
        return s1.compareTo(s2) == 0;
        // compareTo() compares two strings lexicographically (dictionary order).
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first string:");
        String s1 = sc.nextLine();

        System.out.println("Enter second string:");
        String s2 = sc.nextLine();

        System.out.println(areStringSame(s1, s2));

        sc.close();

    }
}
