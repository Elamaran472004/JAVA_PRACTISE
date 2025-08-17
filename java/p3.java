public class p3 {
    public void pattern(int n){
        for(int i=1;i<=(n*2)-1;i++){
            int rowchange= i>n ? (n*2)-i:i;
            for(int j=1;j<=rowchange;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int n=5;
        p3 p = new p3();
        p.pattern(n);
    }
}
