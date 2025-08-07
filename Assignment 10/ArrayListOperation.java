import java.util.ArrayList;
import java.util.Collections;

public class ArrayListOperation{
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>();

        colors.add("red");
        colors.add("green");
        colors.add("blue");

        colors.add(0, "white");

        colors.get(2);

        colors.set(2, "yellow");

        colors.remove(2);

        colors.contains("orange");

        for(String color : colors){
            System.out.println(color);
        }

        @SuppressWarnings("unchecked")

        ArrayList<String> list = (ArrayList<String>) colors.clone();

        Collections.shuffle(list);

        System.out.println("Shuffled List");
        for(String color : list){
            System.out.println(color);
        }


    }
}
