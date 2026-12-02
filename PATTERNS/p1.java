// *****
// *****
// *****
// *****
// *****
import java.util.Scanner;
class p1{
    public static void pat1(int n){
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        pat1(n);
    }
}