package Arrays.findMissingNumber;

import java.util.Scanner;

public class Optimal {
    public static int missingNumber(int[] arr, int n){
        long expectedSum = (long) n*(n+1)/2;
        long actualSum = 0;
        for(int i=0; i<n; i++){
            actualSum += arr[i];
        }
        return (int) (expectedSum - actualSum);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(missingNumber(arr, n));
    }
}
