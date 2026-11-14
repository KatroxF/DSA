
import java.util.*;

public class groupthepeoplegivethegroupsizetheybelongto {
    public static void main(String[] args) {

        int[] arr = {3, 3, 3, 3, 3, 1, 3};

        List<List<Integer>> finallist = new ArrayList<>();

        HashMap<Integer, Integer> map = new HashMap<>();
        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            map.put(i, arr[i]);
            set.add(arr[i]);
        }

        for (int nums : set) {

            List<Integer> list = new ArrayList<>();

            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

                if (entry.getValue() == nums) {
                    list.add(entry.getKey());
                }
            }

            
            for (int i = 0; i < list.size(); i += nums) {

                List<Integer> group = new ArrayList<>();

                for (int j = i; j < i + nums; j++) {
                    group.add(list.get(j));
                }

                finallist.add(group);
            }
        }

        System.out.println(finallist);
    }
}
