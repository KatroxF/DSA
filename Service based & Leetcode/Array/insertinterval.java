import java.util.ArrayList;
import java.util.Arrays;

public class insertinterval {
    public static void main(String[] args) {
        int[][]arr1={{1,3}, {6, 9}};
        int[]arr2={2,5};
        ArrayList<int[]>list=new ArrayList<>();
        boolean count=false;
        int startindex=0;
        if(arr1.length==0 || arr2[0]<arr1[0][0]){
            list.add(arr2);
            count=true;
        }else{
            list.add(arr1[0]);
            startindex=1;
        }
        
        for(int i=startindex;i<arr1.length;i++){
            int[]current=list.get(list.size()-1);
            if(count){
                if(current[1]>=arr1[i][0]){
                    current[1]=Math.max(current[1],arr1[i][1]);


                }else{
                    list.add(arr1[i]);
                }
            }
            else if(current[1]>=arr2[0]){
                current[1]=Math.max(current[1], arr2[1]);
                count=!count;
                if(current[1]>=arr1[i][0]){
                    current[1]=Math.max(arr1[i][1],current[1]);
                }else{
                    list.add(arr1[i]);
                }


            

            }else{
                list.add(arr1[i]);
            }
            

        }
        System.out.println(Arrays.deepToString(list.toArray()));
    }
    
}
