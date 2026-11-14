import java.util.Arrays;

public class squareofsortedarray {
    public static void main(String[] args) {
        int[]nums={-4,-1,0,3,10};
        int left=0;
        int n=nums.length;
        int[] ans = new int[n];
        int right=nums.length-1;
        int index=nums.length-1;
        while(left<=right){
            int l=nums[left]*nums[left];
            int r=nums[right]*nums[right];
            if(l>r){
                ans[index]=l;
                left++;
            }else{
                ans[index]=r;
                right--;
            }
            index--;

        }
        System.out.println(Arrays.toString(ans));
    }
    
}
