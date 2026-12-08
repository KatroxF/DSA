import java.util.Arrays;
import java.util.HashMap;

public class ranktransformerarray1 {
    public static void main(String[] args) {
        int[]arr={100,100,100};
        int[] newarr=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            newarr[i]=arr[i];
        }
        Arrays.sort(newarr);
        int rank=1;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<newarr.length;i++){
            if(!map.containsKey(newarr[i])){
                map.put(newarr[i],rank);
                rank++;
                
            }
            
        }
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                arr[i]=map.get(arr[i]);
            }
        }
        System.out.println(Arrays.toString(arr));
    }
    
}
