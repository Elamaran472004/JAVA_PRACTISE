package java_practise;

public class snake {
    public static void main(String[] args) {
        int n=5;
        int num=1;
        for(int i=0;i<n;i++){
            if(i % 2 == 0){
                for(int j=0;j<n;j++){
                    System.out.printf("%2d ",num);
                    num++;
                }
            }
            else{
                int temp=num+n-1;
                for(int j=0;j<n;j++){
                    System.out.printf("%2d ",temp);
                    temp--;
                    num++;
                }
            }
            System.out.println();
        }
        
    }
}
