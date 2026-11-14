import java.util.*;

public class longestpalindrome{
    public static void main(String[] args) {
        String s="abcabc";
        int count=0;
        boolean oddcount=false;
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            map.put(c,map.getOrDefault(c, 0)+1);
        }
        for(Map.Entry<Character,Integer> freq:map.entrySet()){
            if(freq.getValue() % 2!=0){
                if(oddcount==false){
                    oddcount=true;
                }
                count=count+freq.getValue()-1;
            }else if(freq.getValue() % 2 ==0){
                count=count+freq.getValue();
            }
        }
        if(oddcount==true){
            System.out.println(count+1);
        }else{
            System.out.println(count);
        }
    }
}