import java.util.HashMap;
import java.util.Stack;

public class backspacestring{
    public static void main(String[] args) {
        String s="a##c";
        String t="#a#c";
        Stack<Character> stack1=new Stack<>();
        Stack<Character> stack2=new Stack<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c=='#' && !stack1.isEmpty()){
                stack1.pop();
            }
            else if(stack1.isEmpty() && c=='#'){
                continue;
            }else{
                stack1.push(c);
            }
        }
        for(int i=0;i<t.length();i++){
            char c=t.charAt(i);
            if(c=='#' && !stack2.isEmpty()){
                stack2.pop();
            }else if(stack2.isEmpty() && c=='#'){
                continue;
            }
            else{
                stack2.push(c);
            }
        }
        System.out.println(stack1);
        System.out.println(stack2);
        
    }
}