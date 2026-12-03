// 1 
// 2 3 
// 4 5 6 
// 7 8 9 10 
// 11 12 13 14 15
import java.util.Scanner;
public class p11{
    public static void pat11(int n){
        int a = 1;
        for(int i=0; i<n; i++){
            for(int j=0; j<=i; j++){
                System.out.print(a + " ");
                a++;
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        pat11(n);
        sc.close();
    }
}