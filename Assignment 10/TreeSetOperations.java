import java.util.*;

public class TreeSetOperations {
    public static void main(String[] args) {
        // a. Create and print TreeSet
        TreeSet<String> colors = new TreeSet<>();
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        colors.add("Yellow");
        System.out.println("a. TreeSet: " + colors);

        // b. Iterate through TreeSet
        System.out.println("b. Iterating:");
        for(String color : colors){
            System.out.println(color);
        }

        // c. Add all elements to another TreeSet
        TreeSet<String> newColors = new TreeSet<>();
        newColors.addAll(colors);
        System.out.println("c. New TreeSet: " + newColors);

        // d. Reverse order view
        System.out.println("d. Reverse View: " + colors.descendingSet());

        // e. Get first and last elements
        System.out.println("e. First: " + colors.first());
        System.out.println("e. Last: " + colors.last());

        // f. Clone TreeSet
        @SuppressWarnings("unchecked")
        TreeSet<String> cloneSet = (TreeSet<String>) colors.clone();
        System.out.println("f. Cloned Set: " + cloneSet);

        // g. Get number of elements
        System.out.println("g. Size: " + colors.size());

        // h. Compare two TreeSets
        TreeSet<String> anotherSet = new TreeSet<>(List.of("Red", "Green", "Blue", "Yellow"));
        System.out.println("h. Equal to anotherSet? " + colors.equals(anotherSet));

        // i. Numbers less than 7
        TreeSet<Integer> numbers = new TreeSet<>(List.of(1, 3, 5, 7, 9, 11));
        System.out.println("i. Less than 7: " + numbers.headSet(7));

        // j. Element ≥ given (ceiling)
        System.out.println("j. Ceiling of 6: " + numbers.ceiling(6));

        // k. Element ≤ given (floor)
        System.out.println("k. Floor of 6: " + numbers.floor(6));

        // l. Strictly greater than (higher)
        System.out.println("l. Higher than 7: " + numbers.higher(7));

        // m. Strictly less than (lower)
        System.out.println("m. Lower than 7: " + numbers.lower(7));

        // n. Retrieve & remove first element
        System.out.println("n. Poll First: " + numbers.pollFirst());
        System.out.println("   TreeSet after pollFirst: " + numbers);

        // o. Retrieve & remove last element
        System.out.println("o. Poll Last: " + numbers.pollLast());
        System.out.println("   TreeSet after pollLast: " + numbers);

        // p. Remove a specific element
        numbers.remove(5);
        System.out.println("p. After removing 5: " + numbers);
    }
}
