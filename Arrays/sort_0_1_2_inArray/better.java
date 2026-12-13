package Arrays.sort_0_1_2_inArray;

import java.util.Arrays;
import java.util.Scanner;

public class better {
    public static void sort012(int[] arr, int n){
        int count0 = 0, count1 = 0, count2 = 0;
        for(int i=0; i<n; i++){
            if(arr[i] == 0){
                count0++;
            }
            else if(arr[i] == 1){
                count1++;
            }
            else{
                count2++;
            }
        }
        for(int i=0; i<count0; i++){
            arr[i] = 0;
        }
        for(int i=count0; i<count0 + count1; i++){
            arr[i] = 1;
        }
        for(int i=count0+count1; i<n; i++){
            arr[i] = 2;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }   
        sort012(arr, n);
        System.out.println(Arrays.toString(arr));
    }
}


/*

import java.util.*;

public class better {

    public static int[] sort012(int[] arr, int n) {

        int count0 = 0, count1 = 0, count2 = 0;

        // Count 0s, 1s and 2s
        for (int i = 0; i < n; i++) {

            if (arr[i] == 0)
                count0++;
            else if (arr[i] == 1)
                count1++;
            else
                count2++;
        }

        // Place 0s
        for (int i = 0; i < count0; i++) {
            arr[i] = 0;
        }

        // Place 1s
        for (int i = count0; i < count0 + count1; i++) {
            arr[i] = 1;
        }

        // Place 2s
        for (int i = count0 + count1; i < n; i++) {
            arr[i] = 2;
        }

        return arr;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] result = sort012(arr, n);

        System.out.println(Arrays.toString(result));

        sc.close();
    }
}

*/