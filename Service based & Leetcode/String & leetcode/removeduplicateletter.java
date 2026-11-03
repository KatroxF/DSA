import java.util.HashMap;
import java.util.HashSet;

public class removeduplicateletter {
    public static void main(String[] args) {
        String s="bcabc";
        HashSet<Character> set=new HashSet<>();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            set.add(c);
        }
        for(char c:set){
            sb.append(c);
        }
        System.out.println(sb);
        
    }
    
}
