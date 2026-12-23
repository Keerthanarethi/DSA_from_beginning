package Strings.length_of_string;
import java.util.Scanner;
public class approach1 {
    public int lengthString(String s){
        return s.length();
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        approach1 obj = new approach1();
        String s = "gfg";
        System.out.println(obj.lengthString(s));
    }
}
