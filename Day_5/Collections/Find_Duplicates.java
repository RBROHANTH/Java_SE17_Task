import java.util.*;
import java.util.stream.*;

public class Find_Duplicates {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(5, 2, 3, 5, 1, 2, 4, 4, 4);

        // Method 1: Using HashSet - if add() returns false, it's a duplicate
        Set<Integer> seen1 = new HashSet<>();
        Set<Integer> duplicates1 = new LinkedHashSet<>();
        for (Integer num : list) {
            if (!seen1.add(num)) {
                duplicates1.add(num);
            }
        }
        System.out.println("HashSet: " + duplicates1);

        // Method 2: Using Collections.frequency()
        Set<Integer> duplicates2 = list.stream()
                .filter(n -> Collections.frequency(list, n) > 1)
                .collect(Collectors.toCollection(LinkedHashSet::new));
        System.out.println("Frequency: " + duplicates2);

        // Method 3: Using Stream groupingBy + counting
        Set<Integer> duplicates3 = list.stream()
                .collect(Collectors.groupingBy(n -> n, LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toCollection(LinkedHashSet::new));
        System.out.println("GroupingBy: " + duplicates3);
    }
}
    }
}
