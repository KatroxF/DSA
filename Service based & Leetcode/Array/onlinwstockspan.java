import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;

public class onlinwstockspan {
    public static void main(String[] args) {
        int[]arr={100, 80, 60, 70, 60, 75, 85};
        ArrayList<Integer> list=new ArrayList<>();
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<arr.length;i++){
            list.add(1);
        }
        for(int i=arr.length-1;i>=0;i--){
            while(!st.empty() && arr[i]>arr[st.peek()]){
                int index=st.pop();
                list.set(index,index-i);
            }
            st.push(i);

        }
        while (!st.empty()) {
            int index = st.pop();
            list.set(index, index + 1);
        }
        int[] ans = new int[arr.length];

        for (int j = 0; j < arr.length; j++) {
            ans[j] = list.get(j);
        }
        System.out.println(Arrays.toString(ans));
    }
    
}
