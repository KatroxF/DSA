import java.util.*;

public class removeduplicateletter{
    public static void main(String[]args){
        String s="bcabc";
        Stack<Character> st=new Stack<>();
        HashMap<Character,Integer> map=new HashMap<>();
        HashSet<Character> seen=new HashSet<>();
        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),i);
        }
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(seen.contains(c)){
                continue;
            }
             while(!st.isEmpty() && c<st.peek() && map.get(st.peek())>i){
                char removed=st.pop();
                seen.remove(removed);
            
        }
        st.push(c);
        seen.add(c);

        }
        StringBuilder ans = new StringBuilder();

        for (char c : st) {
            ans.append(c);
        }

        System.out.println(ans);
       
    }
}