import java.util.ArrayList;

public class summaryranges {
    public static void main(String[] args) {
        int[]arr={0,2,3,4,6,8,9};
        ArrayList<String> list=new ArrayList<>();
        StringBuilder sb=new StringBuilder();
        int i=0;
        int j=1;
        while(i<arr.length){
            
            while(j < arr.length && arr[j] - 1 == arr[j-1]){
                j++;
            }
            
            if(j-i>1){
                sb.append(arr[i]+"-->"+arr[j-1]);
                i=j;
                if(j==arr.length-1){
                    sb.append(arr[j]);
                break;
            }
                j++;
                
            }else{
                sb.append(arr[i]);
                i++;
                j++;
            }

            
        }
        System.out.println(sb);
    }
    
}
