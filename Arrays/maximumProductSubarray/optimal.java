package Arrays.maximumProductSubarray;

public class optimal {
    public static int maxproduct(int[] arr, int n){
        int maxpro = arr[0];
        int minpro = arr[0];
        int result = arr[0];
        for(int i=1; i<n; i++){
            if(arr[i] < 0){
                int temp = maxpro;
                maxpro = minpro;
                minpro = temp;
            }
            maxpro = Math.max(arr[i], maxpro*arr[i]);
            minpro = Math.min(arr[i], minpro*arr[i]);
            result = Math.max(result, maxpro);
        }
        return result;
    }
}
