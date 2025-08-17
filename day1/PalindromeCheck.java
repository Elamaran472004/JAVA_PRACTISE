import java.util.*;

public class PalindromeCheck {
    public static boolean isPalin(String s, int i, int j) {
        if(i >= j) return true;
        if(s.charAt(i) != s.charAt(j)) return false;
        return isPalin(s, i+1, j-1);
    }

    public static void main(String[] args) {
        System.out.print("Enter input: ");
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.println(isPalin(s, 0, s.length()-1));
    }
}
