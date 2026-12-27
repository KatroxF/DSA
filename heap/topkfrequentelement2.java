import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.*;

public class topkfrequentelement2 {
    public static void main(String[] args) {

        int[] arr = {1, 1, 1, 2, 2, 3};
        int k = 2;
        int[] ans = new int[k];

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        PriorityQueue<Map.Entry<Integer, Integer>> pq =
            new PriorityQueue<>(
                (a, b) -> a.getValue() - b.getValue()
            );

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            pq.offer(entry);

            if (pq.size() > k) {
                pq.poll();
            }
        }

        for (int i = 0; i < k; i++) {
            ans[i] = pq.poll().getKey();
        }

        System.out.println(Arrays.toString(ans));
    }
}