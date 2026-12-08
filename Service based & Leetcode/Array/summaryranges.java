
import java.util.ArrayList;

public class summaryranges {
    public static void main(String[] args) {
        int[] arr = {0, 2, 3, 4, 6, 8, 9};

        ArrayList<String> list = new ArrayList<>();

        int i = 0;
        int j = 1;

        while (i < arr.length) {

            while (j < arr.length && arr[j] - 1 == arr[j - 1]) {
                j++;
            }

            if (j - i > 1) {
                list.add(arr[i] + "->" + arr[j - 1]);
                i = j;

                if (j == arr.length - 1) {
                    list.add(String.valueOf(arr[j]));
                    break;
                }

                j++;

            } else {
                list.add(String.valueOf(arr[i]));
                i++;
                j++;
            }
        }

        System.out.println(list);
    }
}
