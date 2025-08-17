package java_practise;

public class traverse {
    public static void main(String[] args) {
        int[] nums={1,2,3,4,5};
        int start=4;
        int end=1;
        int increment=1 ;
        if(start>end){
            increment=-1;
        }

        while(start!=end){
            System.out.println(nums[start]);
            start=start+increment;
        }
        System.out.print(nums[start]);
    }
}
