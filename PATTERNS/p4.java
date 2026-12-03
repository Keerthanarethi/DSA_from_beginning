// 1
// 22
// 333
// 4444
// 55555
import java.util.Scanner;
public class p4{
    public static void pat4(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print(i);
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        pat4(n);
    }
}
