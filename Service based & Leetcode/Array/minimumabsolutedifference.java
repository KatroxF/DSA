import java.util.*;

public class minimumabsolutedifference {
    public static void main(String[] args) {
        int[]arr={4,2,1,3};
        ArrayList<ArrayList<Integer>> finallist=new ArrayList<>();
        int min=Integer.MAX_VALUE;
        Arrays.sort(arr);
        for(int i=0;i<arr.length-1;i++){
            min=Math.min(Math.abs(arr[i]-arr[i+1]),min);
        }
        for(int i=0;i<arr.length-1;i++){
            if(Math.abs(arr[i]-arr[i+1])==min){
                ArrayList<Integer> list = new ArrayList<>();
                list.add(arr[i]);
                list.add(arr[i+1]);
                finallist.add(list);
                

            }
            
            
        }
        System.out.println(finallist);

    }
    
}
