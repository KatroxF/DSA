import java.util.Arrays;

public class maxunitoftrucks {
    public static void main(String[] args) {
        int[][]arr={
    {5, 10},
    {2, 5},
    {4, 7},
    {3, 9}};
        int maxtrucksize=10;
        int totaltrucksize=0;
        int boxes=0;
        Arrays.sort(arr,(a,b)->Integer.compare(b[1],a[1]));
        System.out.println(Arrays.deepToString(arr));
        for(int i=0;i<arr.length;i++){
            int trucksize=arr[i][0];
            int boxcapacity=arr[i][1];
            int remaining=maxtrucksize-totaltrucksize;
            totaltrucksize+=trucksize;
            if(totaltrucksize>maxtrucksize){
                trucksize=remaining;
                boxes=boxes+trucksize*boxcapacity;
                break;
                
            }

            boxes=boxes+trucksize*boxcapacity;
            
           
            
        }
        System.out.println(boxes);
    }
    
}
