import java.util.*;
public class partitionarrayaccordingtogivenpivot1 {
    public static void main(String[] args) {
        int[]arr={9,12,5,10,14,3,10};
        int pivot=10;
        int index=0;
        int[]ans=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            if(arr[i]<pivot){
                ans[index++]=arr[i];
                
            }

        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]==pivot){
                ans[index++]=arr[i];
            }

        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]>pivot){
                ans[index++]=arr[i];
            }

        }
        System.out.println(Arrays.toString(ans));
        
        
        
    }
    
}
