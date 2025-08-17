class p2{
    public void printPattern(int n){
        for(int i=n;i>=1;i--){
            for(int j=i;j>=1;j--){
                System.out.print(j +" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int n=5;
        p2 p = new p2();
        p.printPattern(n);
    }
}
