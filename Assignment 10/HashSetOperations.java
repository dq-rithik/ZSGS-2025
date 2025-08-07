import java.util.*;

public class HashSetOperations {
    public static void main(String[] args) {

        // a. Append elements to a HashSet
        HashSet<String> set1 = new HashSet<>();
        set1.add("Apple");
        set1.add("Banana");
        set1.add("Cherry");
        System.out.println("a. HashSet: " + set1);

        // b. Iterate through all elements
        System.out.println("b. Iterating:");
        for(String fruit : set1){
            System.out.println(fruit);
        }

        // c. Get the number of elements
        System.out.println("c. Size: " + set1.size());

        // d. Empty the HashSet
        set1.clear();
        System.out.println("d. Cleared HashSet: " + set1);

        // e. Test if empty
        System.out.println("e. Is Empty? " + set1.isEmpty());

        // Re-adding elements for next operations
        set1.add("Apple");
        set1.add("Banana");
        set1.add("Cherry");

        // f. Clone a HashSet
        @SuppressWarnings("unchecked")
        HashSet<String> set2 = (HashSet<String>) set1.clone();
        System.out.println("f. Cloned HashSet: " + set2);

        // g. Convert HashSet to Array
        String[] array = new String[set1.size()];
        set1.toArray(array);
        System.out.println("g. Array: " + Arrays.toString(array));

        // h. Convert HashSet to TreeSet
        TreeSet<String> treeSet = new TreeSet<>(set1);
        System.out.println("h. TreeSet: " + treeSet);

        // i. Convert HashSet to ArrayList
        ArrayList<String> list = new ArrayList<>(set1);
        System.out.println("i. ArrayList: " + list);

        // j. Compare two HashSets
        HashSet<String> set3 = new HashSet<>();
        set3.add("Dog");
        set3.add("Cat");
        set3.add("Horse");
        boolean isEqual = set1.equals(set3);
        System.out.println("j. Are set1 and set3 equal? " + isEqual);
    }
}
