import java.util.*;

public class RemoveX {
    public static String removeX(String s) {
        if(s.isEmpty()) return "";
        char first = s.charAt(0);
        if(first == 'x') return removeX(s.substring(1));
        return first + removeX(s.substring(1));
    }

    public static void main(String[] args) {
         System.out.println("Enter input: ");
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
       
        System.out.println(removeX(input));
    }
}

