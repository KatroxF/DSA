public class mergestringalternate {
    public static void main(String[] args) {
        String word1="abc";
        String word2="pqr";
        StringBuilder sb=new StringBuilder();
        int n=word1.length();
        int m=word2.length();
        int i=0;
        int j=0;
        boolean istrue=true;
        while(i<n && j<m){
            if(istrue){
                sb.append(word1.charAt(i));
                istrue=!istrue;
                i++;
                
            }else{
                sb.append(word2.charAt(j));
                istrue=!istrue;
                j++;
            }

        }
        while(i<n){
            sb.append(word1.charAt(i));
            i++;
        }
        while(j<m){
            sb.append(word2.charAt(j));
            j++;
        }
       
    
        System.out.println(sb);
    }
    
}
