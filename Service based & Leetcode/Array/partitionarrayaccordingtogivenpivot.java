import java.util.Arrays;

public class partitionarrayaccordingtogivenpivot {
    public static void main(String[] args) {
        int[]arr={9,12,5,10,14,3,10};
        int pivot=10;
        int low=0;
        int high=arr.length-1;
        int mid=0;
        while(mid<=high){
            if(arr[mid]<pivot){
                int temp=arr[low];
                arr[low]=arr[mid];
                arr[mid]=temp;
                low++;
                mid++;

            }else if(arr[mid]==pivot){
                mid++;
            }else{
                int temp=arr[mid];
                arr[mid]=arr[high];
                arr[high]=temp;
                high--;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
    
}
