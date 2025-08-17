import java.util.*;

public class RemoveDuplicates {
    public static String removeDup(String s) {
        if(s.length() <= 1) return s;
        if(s.charAt(0) == s.charAt(1)) return removeDup(s.substring(1));
        return s.charAt(0) + removeDup(s.substring(1));
    }

    public static void main(String[] args) {
        System.out.print("Enter input:");
        Scanner sc = new Scanner(System.in);
        String input = sc.next();
        System.out.println(removeDup(input));
    }
}
