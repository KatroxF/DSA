import java.util.*;
public class mergeintervals {
    public static void main(String[] args) {
        int[][]arr={{1,3},{2,6},{8,10},{15,18}};
        Arrays.sort(arr,(a,b)->Integer.compare(a[0], b[0]));
        ArrayList<int[]>list=new ArrayList<>();
        list.add(arr[0]);
        for(int i=1;i<arr.length;i++){
            int[]current=list.get(list.size()-1);
            if(arr[i][0]<=current[1]){
                current[1]=Math.max(current[1],arr[i][1]);
            }else{
                list.add(arr[i]);
            }
        }
       System.out.println(Arrays.deepToString(list.toArray()));
    }
    
}
