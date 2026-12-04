import java.util.*;
public class FrequencyOfElements {
    public static void main(String[] args) {
        int[] arr = {2, 3, 2, 5, 3, 2, 8};

        HashMap<Integer, Integer> map = new LinkedHashMap<>();

        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int key : map.keySet()) {
            System.out.println(key + " = " + map.get(key) + " times");
        }
    }

   
}
