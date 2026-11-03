import java.util.Arrays;

public class stringfrearray{
    public static void main(String[] args) {
        String s="aababc";
        int[] freq=new int[26];
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            freq[ch-'a']++;
        }
        System.out.println(Arrays.toString(freq));
    }
}