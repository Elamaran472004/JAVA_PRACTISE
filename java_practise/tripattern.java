package java_practise;

public class tripattern {
    public static void main(String[] args) {
        int n=5;
        for(int i=1;i<=n;i++){
            int value=i;
            int gap=n-1;
            for(int j=1;j<=i;j++){
                System.out.printf("%2d ",value);
                value=value+gap;
                gap--;
                
            }
            System.out.println();
        }
    }
}
