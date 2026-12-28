import java.util.ArrayList;

public class majoritelement2 {
    public static void main(String[] args) {
        int[] arr={1, 2, 3, 1, 2, 1, 1, 3, 2, 2, 2};
        ArrayList<Integer>list=new ArrayList<>();
        int element1=arr[0];
        int element2=arr[1];
        int count1=1;
        int count2=1;
        for(int i=2;i<arr.length;i++){
             if(arr[i]==element1){
                count1++;
            }else if(arr[i]==element2){
                count2++;
            }
            else if(count1==0){
                element1=arr[i];
                count1=1;
            }else if(count2==0){
                element2=arr[i];
                count2=1;
            }
            else{
                count1--;   
                count2--;
            }
        }
        int newcount1=0;
        int newcount2=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==element1){
                newcount1++;
            }else if(arr[i]==element2){
                newcount2++;
            }
            
        }
        if(newcount1>arr.length/3){
            list.add(element1);
        }
        if(newcount2>arr.length/3){
            list.add(element2);
        }
        System.out.println(list);
        
    }
    
}
