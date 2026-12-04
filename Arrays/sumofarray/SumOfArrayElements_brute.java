package Arrays.sumofarray;
import java.util.Scanner;
public class SumOfArrayElements_brute{
    public static int summ(int[] arr, int n){
        int sum = 0;
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(i==j){
                    sum+=arr[i];
                }
            }
        }
        return sum;
    } 
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(summ(arr, n));
        sc.close();
    }
}

//Time Complexity = O(n^2)
//Space Complexity = O(1)
