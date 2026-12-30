package Strings;

public class basics_strings {
    public static void main(String[] args)
    {
        // Declare String without using new operator
        String s = "GeeksforGeeks";

        // Prints the String.
        System.out.println("String s = " + s);

        // Declare String using new operator
        String s1 = new String("GeeksforGeeks");

        // Prints the String.
        System.out.println("String s1 = " + s1);

        String s2 = "java";     
        s2.concat(" rules");
        System.out.println("s2 refers to " + s2);

        s2.length();

        int count = 0;
        for(char c : s2.toCharArray()){
            count++;
        }
        System.out.println(count);
    }
}
