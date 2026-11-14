import java.util.ArrayList;

public class findkcloseelement{
    public static void main(String[] args) {
        int[]arr={1};
        int k=1;
        int x=1;
        int left=0;
        int right=arr.length-1;
        ArrayList<Integer> list=new ArrayList<>();
        while(left<=right){
            if(right-left+1==k){
                for(int i=left;i<=right;i++){
                    list.add(arr[i]);
                }

            }
            if(Math.abs(arr[left]-x)<=Math.abs(arr[right]-x)){
                right--;
            }else if(Math.abs(arr[left]-x)>Math.abs(arr[right]-x)){
                left++;
                
            }
            
        }
        System.out.println(list);
    }
}