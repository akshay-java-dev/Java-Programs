import java.util.LinkedHashMap;

public class ArrayElementFrequency {
    public static void main(String[] args) {

        int[] arr = {1, 2, 2, 3, 3, 3, 4};

        LinkedHashMap<Integer, Integer> map = new LinkedHashMap<>();

        for (int num : arr) {

            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int key : map.keySet()) {

            System.out.println(key + " occurs "
                    + map.get(key) + " times");
        }
    }
}
