import java.util.*;
public class findtargetindicesaftersort {
    public static void main(String[] args) {
        int[]arr={1,2,5,2,3};
        int target=2;
        Arrays.sort(arr);
        int s=0;
        int e=arr.length-1;
        ArrayList<Integer> list=new ArrayList<>();
        while(s<=e){
            int mid=s+(e-s)/2;
            if(target<arr[mid]){
                e=mid-1;
            }else if(target>arr[mid]){
                s=mid+1;
            }else{
                int first = mid;
                int last = mid;
                while(first>0 && arr[first-1]==target){
                    first--;
                
                    
                }while(last<arr.length-1 && arr[last+1]==target){
                    last++;
                }
                for(int i=first;i<=last;i++){
                    list.add(i);
                    
                }
                System.out.println(list);
                return;
                
            }
        }
        System.out.println(list);
        
       
    }
    
}
