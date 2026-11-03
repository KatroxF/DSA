import java.util.*;

public class timeneededtobuytickets {
    public static void main(String[] args) {
        int[]tickets={2,3,2};
        int k=2;
        Queue<Integer> qu=new LinkedList<>();
        int time=0;
        for(int i=0;i<tickets.length;i++){
            qu.offer(i);
        }
        while(!qu.isEmpty()){
            if(tickets[k]==0){
                System.out.println(time);
                return;

            }
            int person = qu.poll();
                tickets[person]--;
                time++;
            if(tickets[person]>=1){
                qu.offer(person);
            }
                
                
                
                
            
            


        }
        System.out.println(time);

        


    }
    
}
