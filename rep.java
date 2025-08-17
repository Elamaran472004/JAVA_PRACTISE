import java.util.*;
public class rep {
    public static void main(String[] args) {
        String s="swiss";
        HashMap<Character,Integer> map=new HashMap<Character,Integer>();
        for(char c:s.toCharArray()){
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        char m = 0;
        for(char n : map.keySet()){
            if(map.get(n)==1){
                m = n;
                break;
            }
        }
        if(m==0){
            System.out.println("No characters found");
        }
        else {System.out.println("The character is "+ m);}
    }
}
