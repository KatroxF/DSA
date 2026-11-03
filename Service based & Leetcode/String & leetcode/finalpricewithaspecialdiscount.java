import java.util.ArrayList;
import java.util.Stack;

public class finalpricewithaspecialdiscount {
    public static void main(String[] args) {
        int[] prices={8,4,6,2,3};
        Stack<Integer> st=new Stack<>();
        ArrayList<Integer> list=new ArrayList<>();
        int i=0;
        while(i<prices.length){
            if(st.isEmpty()){
                st.add(prices[i]);
                i++;
            }else{
                if(st.peek()>prices[i]){
                    list.add(st.pop()-prices[i]);
                    st.push(prices[i]);
                    i++;
                }else{
                    
                }

            }
                
            
        }
        System.out.println(list);
    }
    
}
