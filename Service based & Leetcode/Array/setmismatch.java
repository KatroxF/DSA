import java.util.*;
public class setmismatch {
    public static void main(String[] args) {
        int[]nums={3,2,3,4,6,5};
        Arrays.sort(nums);
       int duplicate=-1;
       int missing=-1;
        Set<Integer> set=new HashSet<>();
        for(int i=0;i<nums.length;i++){
           if(set.contains(nums[i])){
            duplicate=nums[i];
            
        }
           else {
            set.add(nums[i]);
            
        }
        }
        for(int i=1;i<=nums.length;i++){
            if(!set.contains(i)){
                missing=i;
                break;
            }
            
        }
        System.out.println(duplicate);
        System.out.println(missing);
       
    }
    
}
