package Strings.checkBinary;
import java.util.*;
public class appro1 {
    public static boolean reve(String s){
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) != '0' && s.charAt(i) != '1'){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(reve(s));
    }
}
