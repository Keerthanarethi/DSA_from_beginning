package Strings.checkForSubstring;

public class method1 {
    public static int firstOccurence(String txt, String pat){
        int idx = txt.indexOf(pat);
        if(idx != -1){
            return idx;
        }
        return -1;
    }
}
// TC = O(n + m)
// SC = O(1)