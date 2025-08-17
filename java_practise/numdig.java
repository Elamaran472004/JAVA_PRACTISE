package java_practise;

public class numdig {
    public static void main(String[] args) {
        int n=5;
        int num=1;
        static int temp;
        for(int i=1;i<=n;i++){
            int gap=i+1;
            int value=num;
            for(int j=1;j<=n;j++){
                if(i+j<=n+1){
                    System.out.printf("%2d ",value);
                    value=value+gap;
                    gap++;
                    
                }
                else{
                     temp=value-1;
                     gap=n;
                    System.out.printf("%2d ",temp);
                    temp=temp-gap;
                    gap--;
                }
            }
            num=num+i;
            System.out.println();
        }
    }
}
