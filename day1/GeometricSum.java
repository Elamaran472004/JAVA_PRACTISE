import java.util.*;

public class GeometricSum {
    
    public static double powerOfTwo(int k) {
        if (k == 0) return 1;
        return 2 * powerOfTwo(k - 1);
    }

    public static double geoSum(int k) {
        if (k == 0) return 1;
        return 1 / powerOfTwo(k) + geoSum(k - 1);
    }

    public static void main(String[] args) {
        System.out.print( " Enter k for geometric sum: ");
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        System.out.printf("%.5f\n", geoSum(k));
    }
}
