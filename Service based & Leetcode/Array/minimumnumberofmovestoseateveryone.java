import java.util.*;
public class minimumnumberofmovestoseateveryone{
    public static void main(String[] args) {
        int[]seats={3,1,5};
        int[]students={2,7,4};
        Arrays.sort(seats);
        Arrays.sort(students);
        int i=0;
        int j=0;
        int count=0;
        while(i<seats.length){
            int current=Math.abs(seats[i]-students[j]);
            i++;
            j++;
            count=count+current;
        }
        System.out.println(count);
    }
}