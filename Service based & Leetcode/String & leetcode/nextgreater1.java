import java.util.Arrays;
import java.util.HashMap;
import java.util.Stack;

public class nextgreater1 {
    public static void main(String[] args) {
        int[] arr1={4,1,2};
        int[] arr2={1,3,4,2};
        Stack<Integer> st = new Stack<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:arr2){
            while(!st.isEmpty() && num>st.peek()){
                map.put(st.pop(),num);
            }
            st.push(num);
        }
        while(!st.isEmpty()){
            map.put(st.pop(),-1);

        }
        int[] ans=new int[arr1.length];
        for(int i=0;i<arr1.length;i++){
            ans[i]=map.get(arr1[i]);
        }
        System.out.println(Arrays.toString(ans));
    }
    
}
