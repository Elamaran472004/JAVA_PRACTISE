package java_practise;

public class numpat2 {
    public static void main(String[] args) {
        int n=5;
        int num=n;
        for(int i=1;i<=n;i++){
            int value=num;
            int gap=n-i+2;
            for(int j=1;j<=n;j++){
            if((i+j)<n+1){
                System.out.print("   ");
            }
            else{
                System.out.printf("%2d ",value);
                value=value-gap;
                gap++;
            }
        }
        num=num+(n-i);
        System.out.println();
        }
    }
}
