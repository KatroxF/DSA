import java.util.*;

public class containduplicate2 {
    public static void main(String[] args) {
        int[]arr={1,2,3,1,2,3};
        int k=2;
        HashMap<Integer,ArrayList<Integer>>map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(!map.containsKey(arr[i])){
                map.put(arr[i],new ArrayList<>());
            }
            map.get(arr[i]).add(i);
        }
        boolean valid=false;
        for(Map.Entry<Integer,ArrayList<Integer>>entry:map.entrySet()){
            ArrayList<Integer> indices=entry.getValue();
            if(indices.size()>1){
                for(int i=0;i<indices.size()-1;i++){
                    int count=indices.get(i+1)-indices.get(i);
                    if(count<=k){
                        valid=true;
                        System.out.println(valid);
                        return;
                    }

                }
            }

        }
        System.out.println(valid);
       
        
    }
    
}
