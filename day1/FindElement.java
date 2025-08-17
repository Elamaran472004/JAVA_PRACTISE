import java.util.*;

public class FindElement {
    public static boolean find(int[] arr, int x, int idx) {
        if(idx >= arr.length) return false;
        if(arr[idx] == x) return true;
        return find(arr, x, idx + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for(int i = 0; i < n; i++) arr[i] = sc.nextInt();
        System.out.print("Enter value to find: ");
        int x = sc.nextInt();
        System.out.println(find(arr, x, 0));

    }
}
