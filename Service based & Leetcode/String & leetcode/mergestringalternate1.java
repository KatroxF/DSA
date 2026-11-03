public class mergestringalternate1 {
    public static void main(String[] args) {
        String word1="abc";
        String word2="pqr";
        StringBuilder sb=new StringBuilder();
        int i = 0;
        int j = 0;
        int n=word1.length();
        int m=word2.length();
        while (i < n || j < m) {

           if (i < n) {
        sb.append(word1.charAt(i));
        i++;
      }

         if (j < m) {
        sb.append(word2.charAt(j));
        j++;
      }
   }


    }
    
}
