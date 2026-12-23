package BinarySearch.row_with_maximum_1s;
import java.util.*;
public class bruteforce {
    public static int row1s(int[][] mat){
        int m = mat.length;
        int n = mat[0].length;
        int maxOnes = 0;
        int rowIndex = -1;
        for(int i=0; i<m; i++){
            int count = 0;
            for(int j=0; j<n; j++){
                if(mat[i][j] == 1){
                    count++;
                }
            }
            if(count > maxOnes){
                maxOnes = count;
                rowIndex = i;
            }
        }
        return rowIndex;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter m and n: ");
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[][] mat = new int[m][n];
        System.out.println("Enter " + (m * n) + " elements (0 or 1):");
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                mat[i][j] = sc.nextInt();
            }
        }
        System.out.println(row1s(mat));
    }
}
// TC = O(m * n)
// SC = O(1)