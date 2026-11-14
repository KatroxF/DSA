public class Lemonade{
    public static void main(String[]args){
        int[] bills={5,5,5,10,20};
        int count1=0;
        int count2=0;
        int count3=0;
        for(int i=0;i<bills.length;i++){
            if(bills[i]==5){
                count1++;
            }else if(bills[i]==10){
                if(count1>0){
                    count1--;
                    count2++;
                }else{
                    System.out.println("false");
                    return;
                }
                
            }else if(bills[i]==20){
                if(count2>0 && count1>0){
                    count2--;
                    count1--;
                }else if(count1>=3){
                    count1=count1-3;
                }else{
                    System.out.println("false");
                    return ;
                }
            }

        }
        System.out.println("true");
    }
}