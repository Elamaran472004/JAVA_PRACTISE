package java_practise;

public class onetwo {
    public static void main(String[] args) {
        // int n=5;
        // int dec=n;
        // for(int i=1;i<=n;i++){
        //     int temp=i;
        //     for(int j=1;j<=dec;j++){
        //         System.out.print(temp);
        //         temp++;
        //     }
        //     dec--;
        //     for(int k=1;k<i;k++){
        //         System.out.print(k);
        //     }
         
        //  System.out.println();
        // }
        
        int n = 5;
        for (int i = 1; i <= n; i++) {
            int val = i;
            for (int j = 1; j <= n; j++) {
                if ((i+j) <= n + 1) {
                    System.out.print(val + " ");
                    val =  val + 1;
                } else {
                    System.out.print((n + j) - ((n*2) - (i-1)) + " ");
                }
            }

            System.out.println();
        }
    } 
}
