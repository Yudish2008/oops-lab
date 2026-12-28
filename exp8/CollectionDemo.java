import java.util.*;

// Exp 8: Collections and Generics
public class CollectionDemo {
    static <T extends Comparable<T>> T max(List<T> list) {
        T best = list.get(0);
        for (T t : list) if (t.compareTo(best) > 0) best = t;
        return best;
    }

    public static void main(String[] args) {
        System.out.println("Name: Yudish R | Reg No: 2117250020529");
        System.out.println("Exp 8: Collections and Generics\n");
        List<Integer> nums = new ArrayList<>(Arrays.asList(42, 7, 19, 88, 3));
        Collections.sort(nums);
        System.out.println("Sorted list: " + nums);
        System.out.println("Max: " + max(nums));

        Map<String, Integer> marks = new TreeMap<>();
        marks.put("Arun", 81);
        marks.put("Meena", 94);
        marks.put("Ravi", 67);
        for (Map.Entry<String, Integer> e : marks.entrySet())
            System.out.println(e.getKey() + " -> " + e.getValue());

        Set<String> set = new HashSet<>(Arrays.asList("java", "oop", "java", "lab"));
        System.out.println("Unique set size: " + set.size());
    }
}
