package Strings.reverseAString;

import java.util.Scanner;

public class method3 {
    public static String reve(String s){
        int left = 0;
        int right = s.length()-1;
        char[] arr = s.toCharArray();
        while(left < right){
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        return new String(arr);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(reve(s));
    }
}
