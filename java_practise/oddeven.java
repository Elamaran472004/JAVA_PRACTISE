package java_practise;

public class oddeven {
    public static void main(String[] args) {
        int n=5;
        int odd=1;
        int even=2;
        for(int i=0;i<n;i++)
        {
            if(i%2==0){
            for(int j=0;j<n;j++)
            {
                System.out.print(odd+" ");
                odd=odd+2;
            }
            }
            else{
                for(int j=0;j<n;j++)
                {
                    System.out.print(even+" ");
                    even=even+2;
                }
            }
            System.out.println();
        }
       
        
    }
    
}
