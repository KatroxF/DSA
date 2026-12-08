import java.util.*;

public class ranktransformofanarray {
    public static void main(String[] args) {
        int[]arr={100,100,100};
        HashMap<Integer,Integer> map=new HashMap<>();
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            map.put(arr[i],i);
        }
        System.out.println(map);
        Arrays.sort(arr);
        for (int i = 0; i < arr.length; i++) {
    list.add(0);
}
        for(int i=0;i<arr.length;i++){
            int n=(map.get(arr[i]));
            list.set(n, i+1);
        }
        System.out.println(list);
        
        
    }
    
}
