import java.util.ArrayList;
import java.util.HashMap;
import java.util.*;

public class findallduplicated{
    public static void main(String[] args) {
        int[]arr={4,3,2,7,8,2,3,1};
        HashMap<Integer,Integer> map=new HashMap<>();
        ArrayList<Integer> list=new ArrayList<>();
        for(int nums:arr){
            map.put(nums,map.getOrDefault(nums, 0)+1);
        }
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            if(entry.getValue()>1){
                list.add(entry.getKey());
            }

        }
        System.out.println(list);
    }
}