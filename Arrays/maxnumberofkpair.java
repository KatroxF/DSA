import java.util.*;
public class maxnumberofkpair {
    public static void main(String[] args) {
        int[] nums={1,2,3,4,5};
        int k=5;
        Arrays.sort(nums);
        int i=0;
        int j=nums.length-1;
        int count=0;
        while(i<j){
            if(nums[i]+nums[j]>k){
                j--;
            }else if(nums[i]+nums[j]<k){
                i++;
            }else{
                count++;
                i++;
                j--;
            }
            
        }
        System.out.println(count);

    }
    
}
