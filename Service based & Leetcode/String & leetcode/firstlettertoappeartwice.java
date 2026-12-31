import java.util.*;
public class firstlettertoappeartwice {
    public static void main(String[] args) {
        String s="abcbcbaacz";
        HashSet<Character> set=new HashSet<>();
        char ans=' ';
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(set.contains(c)){
                ans=c;
                break;

            }
            set.add(c);
        }
        System.out.println(ans);

    }
    
}
