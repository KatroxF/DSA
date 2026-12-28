public class boyermoore {
    public static void main(String[] args) {
        int[]arr={2,2,1,1,1,2,2};
        int count=1;
        int element=arr[0];
        for(int i=1;i<arr.length;i++){
            if(count==0){
                element=arr[i];
                count=1;
            }else if(arr[i]==element){
                count++;
            }else{
                count--;
            }

        }
        int count1=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==element){
                count1++;
            }
            if(count1>arr.length/2){
                System.out.println(element);
                return ;
            }

        }
        System.out.println("-1");

    }
    
}
