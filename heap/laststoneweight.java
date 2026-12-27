import java.util.ArrayList;
import java.util.Collections;
import java.util.PriorityQueue;

public class laststoneweight {
    public static void main(String[] args) {
        int[] stones={2,7,4,1,8,1};
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<stones.length;i++){
            pq.offer(stones[i]);
        }
        while(pq.size()>1){
            int first=pq.poll();
            int second=pq.poll();
            if(first!=second){
                pq.offer(first-second);
            }

        }
        System.out.println(pq.isEmpty() ? 0 : pq.peek());
        

    }
    
}
