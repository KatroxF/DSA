import java.util.*;
public class groupanagram {
    public static void main(String[] args) {
        String[] strs={"eat","tea","tan","ate","nat","bat"};
       
        ArrayList<String> list=new ArrayList<>();
        ArrayList<List<String>> finalresult=new ArrayList<>();
        ArrayList<Integer> indices = new ArrayList<>();
        for(int i=0;i<strs.length;i++){
            StringBuilder sb=new StringBuilder();
            char[] arr = strs[i].toCharArray();
            Arrays.sort(arr);
            list.add(new String(arr));
            indices.add(i);
        }
        indices.sort((a,b)-> list.get(a).compareTo(list.get(b)));
        ArrayList<String> result = new ArrayList<>();
        for(int k=0;k<indices.size();k++){
            int indx=indices.get(k);
            if(k==0 || list.get(indices.get(k)).equals(list.get(indices.get(k-1)))){
                result.add(strs[indx]);
            }else{
                finalresult.add(result);
                result=new ArrayList<>();
                result.add(strs[indx]);
            }
        }
         if(!result.isEmpty()) {
            finalresult.add(result);
        }
        System.out.println(finalresult);
        


        
    }
    
}
