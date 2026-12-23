package Strings.length_of_string;
public class approach2 {
    public static int lengthString(String s){
        int count = 0;
        for(char c : s.toCharArray()){
            count++;
        }
        return count;
    }
    public static void main(String[] args){
        String s = "gfg";
        System.out.println(lengthString(s));
    }
}
