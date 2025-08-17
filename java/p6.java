public class p6 {
    public void pattern(int n){
        for(int i=1;i<=n;i++){
            for(int j=n-i;j>=1;j--){
                System.out.print("  ");
            }
            for(int k=1;k<=(i*2)-1;k++){
                System.out.print("* ");
            }
             System.out.println();
        }
    }
    public static void main(String[] args) {
        int n=5;
        p6 p = new p6();
        p.pattern(n);
    }
}
