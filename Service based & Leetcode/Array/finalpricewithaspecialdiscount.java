import java.util.ArrayList;
import java.util.Stack;

public class finalpricewithaspecialdiscount {
    public static void main(String[] args) {
        int[] prices={8,4,6,2,3};
        Stack<Integer> st=new Stack<>();
        ArrayList<Integer> list=new ArrayList<>();
        int i=0;
        for (int price : prices) {
           list.add(price);
         }
        while(i<prices.length){
            while(!st.isEmpty() && prices[st.peek()] >= prices[i]){
                            int index=st.pop();
                            list.set(index,prices[index]-prices[i]);
                            


                    }
                    st.push(i);
                    i++;
            
                    

                

            
                
            
        }
        System.out.println(list);
    }
    
}
