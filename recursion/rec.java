public class rec {
    public static void main(String[] args) {
        int n=50;
        // func(1,n);
        // System.out.println();
        // func1(1,n);
        // System.out.println();
        // func2(n,n);
        // System.out.println();
        // func3(n,n);
        // System.out.println();
        // func4(1,n);
        // System.out.println();
        // sum(n,0);
        System.out.println(sum1(n));
    }
         //recursion to print name n times 
    static void func(int i, int n) {
        if(i>n){
            return;
        }
        System.out.println("Elamaran");
        func(i+1,n);
    }
    //recursion to print numbers from 1 to n
    static void func1(int i, int n) {
        if(i>n){
            return;
        }
        System.out.println(i);
        func1(i+1,n);
    }
    //recursion to print numbers from n to 1
    static void func2(int i, int n) {
        if(i<1){
            return;
        }
        System.out.println(i);
        func2(i-1,n);
    }
    //backtraking to print numbers from 1 to n
    static void func3(int i, int n) {
        if(i<1){
            return;
        }
        func3(i-1,n);
        System.out.println(i);
    }
    //backtraking to print numbers from n to 1
    static void func4(int i, int n) {
        if(i>n){
            return;
        }
        func4(i+1,n);
        System.out.println(i);
    }
    //sum of n numbers 
    static void sum(int i,int sum){
        if(i<1){
            System.out.println(sum);
            return;
        }
        sum(i-1,sum+i);
    }
    //sum using functional;
    static int sum1(int n){
        if(n==0){
            return 0;
        }
        return n+sum1(n-1);
    }
}
