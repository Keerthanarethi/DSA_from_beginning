// 12345
// 1234
// 123
// 12
// 1
import java.util.Scanner;
public class p6{
    public static void pat6(int n){
        for(int i=n; i>0; i--){
            for(int j=1; j<=i; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        pat6(n);
        sc.close();
    }
}
