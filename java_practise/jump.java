package java_practise;

public class jump {
    public static void main(String[] args) {
        int[] nums={4,3,2,1,0,3,0,0};//2 2 1 0 4
        int n=nums.length;
        int i=0; int jump=0;
        while(i<n-1){
            if(nums[i]>nums[i+1]){
                i+=nums[i];
            }
            else{
                i+=nums[i+1];
            }
            jump++;
        }
        System.out.println(jump);
    }
}
