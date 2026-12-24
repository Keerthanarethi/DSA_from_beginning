package Strings.reverseAString;
import java.util.*;
public class method2 {
    public static String reve(String s){
        int left = 0; int right = s.length()-1;
        StringBuilder res = new StringBuilder(s);
        while(left < right){
            char temp = res.charAt(left);
            res.setCharAt(left, res.charAt(right));
            res.setCharAt(right, temp);
            left++;
            right--;
        }
        return res.toString();
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(reve(s));
    }
}

// TC = O(n)
// SC = O(1)