import java.util.*;

public class realtivesortarray {
    public static void main(String[] args) {
        int[]arr1={28,6,22,8,44,17};
        int[]arr2={22,28,8,6};
        HashSet<Integer> set=new HashSet<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int nums:arr2){
            set.add(nums);
        }
        for(int i=0;i<arr1.length;i++){
            map.put(arr1[i],map.getOrDefault(arr1[i],0)+1);
        }
        Arrays.sort(arr1);
        ArrayList<Integer>list1=new ArrayList<>();
        ArrayList<Integer>list2=new ArrayList<>();
        for(int i=0;i<arr1.length;i++){
            if(!set.contains(arr1[i])){
                list1.add(arr1[i]);
            }
        }
        for(int i=0;i<arr2.length;i++){
            int count=0;
            if(map.containsKey(arr2[i])){
                count=map.get(arr2[i]);
                while(count>0){
                    list2.add(arr2[i]);
                    count--;
                }

                

            }
        }
        for(int i=0;i<list1.size();i++){
            list2.add(list1.get(i));
        }
        System.out.println(list2);
        
    }
    
}
