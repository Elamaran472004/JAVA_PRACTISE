import java.util.*;

public class CountZeros {
    public static int count(int n) {
        if(n == 0) return 1; 
        return countZeros(n);
    }

    public static int countZeros(int n) {
        if(n == 0) return 0;
        int count = (n % 10 == 0) ? 1 : 0;
        return count + countZeros(n / 10);
    }

    public static void main(String[] args) {
        System.out.print( "Enter input: ");
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        long num = Long.parseLong(s); 
        System.out.println(count((int) num));
    }
}
