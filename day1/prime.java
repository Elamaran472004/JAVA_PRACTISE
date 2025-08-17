public class prime {
    public static void main(String[] args) {
        int n=10;
        int nprime= nthprime(n);
        System.out.println(nprime);
    }
    public static Boolean isprime(int num){
        if(num<=1) return false;
        if(num==2) return true;
        if(num % 2 ==0) return false;
        for(int i=3;i*i<=num;i+=2){
            if(num % i ==0){
                return false;
            }
        }
        return true;
    }
    public static int nthprime(int n){
        int num=0;
        int count=0;
        while(count<n){
            num++;
            if(isprime(num)){ 
                count++;
            }
        }
        return num;
    }
}
