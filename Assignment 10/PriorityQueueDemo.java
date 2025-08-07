import java.util.*;

public class PriorityQueueDemo {
    public static void main(String[] args) {
        // 1. Create and add colors to a PriorityQueue
        PriorityQueue<String> queue1 = new PriorityQueue<>();
        queue1.add("Red");
        queue1.add("Green");
        queue1.add("Blue");
        queue1.add("Yellow");
        System.out.println("1. PriorityQueue elements: " + queue1);

        // 2. Iterate through all elements
        System.out.println("2. Iterating through elements:");
        for(String color : queue1){
            System.out.println(color);
        }

        // 3. Add all elements to another PriorityQueue
        PriorityQueue<String> queue2 = new PriorityQueue<>();
        queue2.addAll(queue1);
        System.out.println("3. Second PriorityQueue: " + queue2);

        // 4. Insert a given element
        queue1.add("Orange");
        System.out.println("4. After adding 'Orange': " + queue1);

        // 5. Remove all elements
        queue1.clear();
        System.out.println("5. After clearing queue1: " + queue1);

        // 6. Count number of elements
        int size = queue2.size();
        System.out.println("6. Size of queue2: " + size);

        // 7. Compare two PriorityQueues
        PriorityQueue<String> queue3 = new PriorityQueue<>();
        queue3.add("Red");
        queue3.add("Green");
        queue3.add("Blue");
        queue3.add("Yellow");

        boolean areEqual = queue2.equals(queue3);
        System.out.println("7. Are queue2 and queue3 equal? " + areEqual);

        // 8. Retrieve the first element (peek, does not remove)
        String firstElement = queue2.peek();
        System.out.println("8. First element (peek): " + firstElement);
    }
}
