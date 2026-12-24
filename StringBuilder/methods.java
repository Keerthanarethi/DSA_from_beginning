package StringBuilder;

public class methods {
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" world");
        sb.insert(5, " Java");
        sb.replace(0, 5, "Hi");
        sb.delete(2, 7);
        sb.deleteCharAt(8);
        sb.reverse();
        sb.length();
        sb.capacity();
        sb.charAt(6);
        sb.setCharAt(1, 'o');
        sb.substring(5);
        sb.substring(5, 8);
        sb.indexOf("v");
        sb.lastIndexOf("v");
        sb.indexOf("a", 5); // searches forward from 5
        sb.lastIndexOf("a", 5); // searches backward from 5
        sb.toString();
    }
}
