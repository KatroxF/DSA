import java.util.*;

public class groupthepeoplegivethegroupsizetheybelongto1 {
    public static void main(String[] args) {
        int[] arr = {3, 3, 3, 3, 3, 1, 3};
        HashMap<Integer,List<Integer>> map=new HashMap<>();
        List<List<Integer>> finallist=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            map.putIfAbsent(arr[i],new ArrayList<>());
            map.get(arr[i]).add(i);
        }
        for(Map.Entry<Integer,List<Integer>> entry:map.entrySet()){
            int groupsize=entry.getKey();
            List<Integer> people=entry.getValue();
            for(int i=0;i<people.size();i+=groupsize){
                    List<Integer> group=new ArrayList<>();
                    for(int j=i;j<i+groupsize;j++){
                        group.add(people.get(j));
                    }
                    finallist.add(group);
            }

        }
         System.out.println(finallist);
            
        
    }
    
}
