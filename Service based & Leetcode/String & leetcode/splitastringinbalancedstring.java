public class splitastringinbalancedstring {
    public static void main(String[] args) {
        String s="LLLLRRRR";
        int count=0;
        int totalcount=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c=='R'){
                count++;
            }else if(c=='L'){
                count--;
            }
            if(count==0){
                totalcount++;
            }
        }
        System.out.println(totalcount);
    }
    
}
