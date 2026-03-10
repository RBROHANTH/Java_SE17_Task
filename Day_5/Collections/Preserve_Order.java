import java.util.*;
import java.util.stream.*;

public class Preserve_Order {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(5, 2, 3, 5, 1, 2, 4,4,4);

        // Method 1: Using LinkedHashSet
        Set<Integer> set = new LinkedHashSet<>(list);
        System.out.println("LinkedHashSet: " + set);

        // Method 2: Using Stream distinct()
        List<Integer> distinct = list.stream().distinct().collect(Collectors.toList());
        System.out.println("Stream distinct: " + distinct);

        // Method 3: Using manual iteration with contains check
        List<Integer> result = new ArrayList<>();
        for (Integer num : list) {
            if (!result.contains(num)) {
                result.add(num);
            }
        }
        System.out.println("Manual iteration: " + result);

        // Method 4: Using Stream filter with HashSet::add
        Set<Integer> seen = new HashSet<>();
        List<Integer> filtered = list.stream()
                .filter(seen::add)
                .collect(Collectors.toList());
        System.out.println("Stream filter: " + filtered);

        // Method 5: Using Iterator to remove duplicates in place
        List<Integer> copy = new ArrayList<>(list);
        Set<Integer> encountered = new HashSet<>();
        Iterator<Integer> it = copy.iterator();
        while (it.hasNext()) {
            if (!encountered.add(it.next())) {
                it.remove();
            }
        }
        System.out.println("Iterator remove: " + copy);

        // Method 6: Using Collections.frequency()
        List<Integer> freqResult = new ArrayList<>();
        for (Integer num : list) {
            if (Collections.frequency(freqResult, num) == 0) {
                freqResult.add(num);
            }
        }
        System.out.println("Frequency check: " + freqResult);
    }
}
