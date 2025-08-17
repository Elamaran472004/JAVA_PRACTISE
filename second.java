// import java.util.*;
// import java.util.Scanner;
public class second {
    public static void main(String[] args) {
       int[] nums={20,10,40,100,100,99};
       int first=0;int sec=0;
       for(int i=0;i<nums.length;i++){
        if(nums[i]>first && nums[i]> sec){
            sec=first;
            first=nums[i];
        }
        else if(nums[i]>sec && nums[i]<first){
            sec=nums[i];
        }
       }
       if(sec==0){
        System.out.println("no second largest");
       }
       else{System.out.println("The second largest element is "+sec);}
    }
}
