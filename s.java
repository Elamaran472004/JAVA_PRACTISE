import java.util.ArrayList;

public class s {
    public static void main(String[] args) {
        int num=3451;
        ArrayList<Integer> li = new ArrayList<>();
        while(num!=0){
            int temp=num%10;
            li.add(temp);
            num=num/10;
        }
        System.out.println(li);
        int max=0;
        for(int i=0;i<li.size()-1;i++){
            if(li.get(i+1) > li.get(i)){
                max = li.get(i + 1);
            }
        }
        System.out.println("max is "+max);
    }
}
