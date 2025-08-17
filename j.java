import java.util.ArrayList;
public class j {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> li=new ArrayList<>();
        li.add(new ArrayList<>());
        int[] nums={1,2,3,4,5};
        for(int i:nums){
            int n=li.size();
            for(int j=0;j<n;j++){
                ArrayList<Integer> temp=new ArrayList<>();
                for(int k=0;k<li.get(j).size();k++){
                    temp.add(li.get(j).get(k));
                }
                temp.add(i);
                li.add(temp);
            }
        }
        System.out.println(li);
    }
}
