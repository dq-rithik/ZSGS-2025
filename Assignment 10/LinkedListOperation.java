import java.util.Collections;
import java.util.LinkedList;

public class LinkedListOperation {
    public static void main(String[] args) {
        LinkedList<String> cars = new LinkedList<>();

        cars.addLast("Suzuki");
        cars.add("Porsche");
        cars.add("Audi");

        for(String car : cars){
            System.out.println(car);
        }

        Collections.reverse(cars);

        cars.add(3, "Ferrari");

        cars.addFirst("Tata");
        cars.addLast("Renault");

        cars.set(2,"Tata");

        cars.indexOf("Tata");
        cars.lastIndexOf("Tata");
    }
}
