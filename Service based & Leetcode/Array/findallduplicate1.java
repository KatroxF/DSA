import java.util.ArrayList;

public class findallduplicate1 {
    public static void main(String[] args) {
        int[]nums={4,3,2,7,8,2,3,1};
         ArrayList<Integer> list = new ArrayList<>();
         for(int i=0;i<nums.length;i++){
            int indx=Math.abs(nums[i])-1;
            if(nums[indx]<0){
                list.add(indx+1);
            }else{
                nums[indx]=-nums[indx];
            }
         }
         System.out.println(list);


    }
}
