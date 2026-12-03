//     A
//    ABA
//   ABCBA
//  ABCDCBA
// ABCDEDCBA
import java.util.Scanner;
public class p14{
    public static void pat14(int n){
        for(int i=0; i<n; i++){
            for(int j=0;j<n-i-1; j++){
                System.out.print(" ");
            }
            char a = 'A';
            for(int j=0; j<=i; j++){
                System.out.print(a); 
                a++;  
            }
            a--;
            for(int j=i; j>0; j--){
                a--;
                System.out.print(a); 
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        pat14(n);
        sc.close();
    }
}