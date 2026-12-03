// A
// BB
// CCC
// DDDD
// EEEEE
import java.util.Scanner;
public class p13{
    public static void pat13(int n){
        char a = 'A';
        for(int i=0; i<n; i++){
            for(int j=0; j<=i; j++){
                System.out.print(a);   
            }
            a++;
            System.out.println();
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        pat13(n);
        sc.close();
    }
}