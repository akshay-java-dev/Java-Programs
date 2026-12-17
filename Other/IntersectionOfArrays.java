import java.util.HashSet;
import java.util.TreeSet;

public class IntersectionOfArrays {
    public static void main(String[] args) {

        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {3, 4, 5, 6, 7};

        HashSet<Integer> set = new HashSet<>();
        TreeSet<Integer> result = new TreeSet<>();

        for (int num : arr1) {
            set.add(num);
        }

        for (int num : arr2) {

            if (set.contains(num)) {
                result.add(num);
            }
        }

        System.out.println("Common Elements: " + result);
    }
}
