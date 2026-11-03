import java.util.ArrayList;
import java.util.Stack;

public class dailytemperature{
    public static void main(String[]args){
        int[]arr={73,74,75,71,69,72,76,73};
        ArrayList<Integer> list=new ArrayList<>();
        Stack<Integer> st = new Stack<>();
        for (int j = 0; j < arr.length; j++) {
           list.add(0);
       }
        for(int i=0;i<arr.length;i++){
            while(!st.isEmpty() && arr[i]>arr[st.peek()]){
                int index=st.pop();
                list.set(index,i-index);


            }
            st.push(i);
            
        }
        System.out.println(list);

    }
}