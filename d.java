import java.util.HashSet;

public class d {
    public static void main(String[] args) {
        int[] n1={123,45,7890,67,2,90};
        int[] n2={45,7890,123,100};
        int ans=function(n1,n2);
        System.out.println(ans);
        int res=sdigit(ans);
        System.out.println("the answer is "+res);
    }
    private static int sdigit(int sum){
        while (sum >= 10) {
            int temp = 0;
            while (sum > 0) {
                temp += sum % 10;
                sum /= 10;
            }
            sum = temp;
        }
        return sum;
    }
    private static int function(int[] n1,int[] n2){
        HashSet<Integer> set1 = new HashSet<Integer>();
        HashSet<Integer> set2 = new HashSet<Integer>();
        HashSet<Integer> set3 = new HashSet<Integer>();
        for(int i:n1){
            set1.add(i);
        }
        for(int i:n2){
            set2.add(i);
        }
        for(int i:set1){
            if(!set2.contains(i)){
                set3.add(i);
            }
        }
        for(int j:set2){
            if(!set1.contains(j)){
                set3.add(j);
            }
        }
        int sum=0;
        for(int k:set3){
            sum+=k;
        }
        return sum;
    }
}