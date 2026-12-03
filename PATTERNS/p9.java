// 1 
// 0 1 
// 1 0 1 
// 0 1 0 1 
// 1 0 1 0 1
import java.util.Scanner;
public class p9{
    public static void pat9(int n){
        for(int i=0; i<n; i++){
            int e;
            if(i%2 == 0){
                e=1;
            }
            else{
                e=0;
            }
            for(int j=0; j<=i; j++){
                System.out.print(e + " ");
                e = 1 - e;
            }
            System.out.println();
        }
        
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        pat9(n);
        sc.close();
    }
}
