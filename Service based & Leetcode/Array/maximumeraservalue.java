import java.util.HashSet;

public class maximumeraservalue {
    public static void main(String[] args) {
        int[]arr={4,2,4,5,6};
        HashSet<Integer>set=new HashSet<>();
        int left=0;
        int sum=0;
        int maxval=Integer.MIN_VALUE;
        for(int right=0;right<arr.length;right++){
            sum+=arr[right];
            while(set.contains(arr[right])){
                set.remove(arr[left]);
                sum=sum-arr[left];
                left++;
            }
            set.add(arr[right]);
            
            
            maxval=Math.max(maxval,sum);

        }
        System.out.println(maxval);
    }
    
}
