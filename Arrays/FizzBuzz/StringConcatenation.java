package Arrays.FizzBuzz;
import java.util.*;
public class StringConcatenation {
    public static ArrayList<String> fizzBuzz(int n){
        ArrayList<String> res = new ArrayList<>();
        for(int i=1; i<=n; i++){
            String s = " ";
            if(i%3 == 0) s+="Fizz";
            if(i%5 == 0) s+="Buzz";
            if(i%3!=0 && i%5!=0) s+=i;
            res.add(s);
        }
        return res;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(fizzBuzz(n));
    }
}
