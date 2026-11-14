public class setmismatch1 {
    public static void main(String[] args) {
        int[]arr={1,2,2,4};
        int missing=-1;
        int duplicate=-1;
        for(int i=0;i<arr.length;i++){
            int indx=Math.abs(arr[i])-1;
            if(arr[indx]<0){
                duplicate=indx+1;

            }else{
                arr[i]=-arr[i];
            }
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]>0){
                missing=i+1;
            }
        }
        System.out.println(duplicate);
        System.out.println(missing);
    }
    
}
