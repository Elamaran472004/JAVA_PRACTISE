public class p5 {
    public void pattern(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i-1;j++){
                System.out.print("  ");
            }
            for(int k=n-i+1;k>=1;k--){
                System.out.print("* ");
            }
             System.out.println();
        }
    }
    public static void main(String[] args) {
        int n=5;
        p5 p = new p5();
        p.pattern(n);
    }
}

