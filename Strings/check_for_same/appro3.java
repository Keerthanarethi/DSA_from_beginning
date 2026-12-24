package Strings.check_for_same;
import java.util.Scanner;
public class appro3 {
    public static boolean areStringSame(String s1, String s2){
        if(s1.length() != s2.length()){
            return false;
        }
        for(int i=0; i<s1.length(); i++){
            if(s1.charAt(i) != s2.charAt(i)){
                return false;
            }
        }
        return true;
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

// TC = O(n)
// SC = O(1)