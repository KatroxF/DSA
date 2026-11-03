import java.util.HashMap;

public class minnumberofstepstomakestringanagram {
    public static void main(String[] args) {
        String s="leetcode";
        String t="practice";
        int count=0;
        HashMap<Character,Integer>map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            map.put(c,map.getOrDefault(c, 0)+1);

        }
        for(int i=0;i<t.length();i++){
            char c=t.charAt(i);
            if(map.containsKey(c)){
                int val=map.get(c);
                if(val<=0){
                    count++;
                }
                if(val>0){
                    map.put(c,map.getOrDefault(c, 0)-1);
                }
            }else{
                count++;
            }

        }
        System.out.println(count);

    }
    
}
