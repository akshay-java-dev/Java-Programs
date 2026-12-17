import java.util.HashMap;

public class HashingExample {
    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();

        map.put(1, "Akshay");
        map.put(2, "Rahul");
        map.put(3, "Amit");

        System.out.println(map.get(1));
        System.out.println(map.containsKey(2));

        map.remove(3);

        System.out.println("Size: " + map.size());
    }
}
