// 1        1
// 12      21
// 123    321
// 1234  4321
// 1234554321
import java.util.Scanner;
public class p10{
    public static void pat10(int n){
        for(int i=0; i<n; i++){
            for(int j=0; j<=i; j++){
                System.out.print(j+1);
            }
            for(int j=0; j<2*n-2*(i+1); j++){
                System.out.print(" ");
            }
            for(int j=i; j>=0; j--){
                System.out.print(j+1);
            }
            System.out.println();
        }
        
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        pat10(n);
        sc.close();
    }
}