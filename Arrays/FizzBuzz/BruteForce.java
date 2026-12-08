/*Given an integer n, for every positive integer i <= n, the task is to print,
"FizzBuzz" if i is divisible by 3 and 5,
"Fizz" if i is divisible by 3,
"Buzz" if i is divisible by 5
"i" as a string, if none of the conditions are true.
Examples:
Input: n = 3
Output: ["1", "2", "Fizz"]
Input: n = 10
Output: ["1", "2", "Fizz", "4", "Buzz", "Fizz", "7", "8", "Fizz", "Buzz"]
Input: n = 20
Output: ["1", "2", "Fizz", "4", "Buzz", "Fizz", "7", "8", "Fizz", "Buzz", "11", "Fizz", "13", "14", "FizzBuzz", "16", "17", "Fizz", "19", "Buzz"]
*/
package Arrays.FizzBuzz;
import java.util.*;
public class BruteForce {
    public static ArrayList<String> fizzBuzz(int n){
        ArrayList<String> res = new ArrayList<>();
        for(int i=1; i<=n; i++){
            if(i%3 == 0 && i%5 == 0){
                res.add("FizzBuzz");
            }
            else if(i%3 == 0){
                res.add("Fizz");
            }
            else if(i%5 == 0){
                res.add("Buzz");
            }
            else{
                res.add(Integer.toString(i));
            }
        }
        return res;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(fizzBuzz(n));
    }
}
// TC = O(n)
// DC = O(n)