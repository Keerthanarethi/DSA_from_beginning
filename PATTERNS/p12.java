// A
// AB
// ABC
// ABCD
// ABCDE
import java.util.Scanner;
public class p12{
    public static void pat12(int n){
        for(int i=0; i<n; i++){
            char a = 'A';
            for(int j=0; j<=i; j++){
                System.out.print(a);
                a++;
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        pat12(n);
        sc.close();
    }
}