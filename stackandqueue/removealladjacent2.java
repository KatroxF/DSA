import java.util.Stack;

public class removealladjacent2 {
    public static void main(String[] args) {
    String s="deeedbbcccbdaa";
    int k=3;
    Stack<Character> st=new Stack<>();
    Stack<Integer> count=new Stack<>();
    for(int i=0;i<s.length();i++){
        char c=s.charAt(i);
        if(st.isEmpty() || st.peek()!=c){
            st.push(c);
            count.push(1);
        }else if(!st.isEmpty() && st.peek()==c){
            st.push(c);
            count.push(count.peek()+1);
        }if(count.peek()==k){
            for(int j=0;j<k;j++){
            st.pop();
            count.pop();

            }
            

        }
    }
    StringBuilder sb=new StringBuilder();
    for(int i=0;i<st.size();i++){
        sb.append(st.get(i));
        
    }
    System.out.println(sb);
    
    
    
}
}
