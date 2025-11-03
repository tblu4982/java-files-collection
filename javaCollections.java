import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

public class javaCollections {
    public static void main (String[] args){
        // Create a dynamic array
        ArrayList<String> colors = new ArrayList<String>();

        // Add values
        colors.add("Red");
        colors.add("Blue");

        // Accessing value
        System.out.println(colors.get(0));

        // Changing a value
        colors.set(0, "Yellow");

        // Remove a value
        colors.remove(0);

        // Clear a dynamic array
        colors.clear();

        // Get size of dynamic array
        colors.add("Red");
        colors.add("Blue");
        colors.add("Green");

        int size = colors.size();

        System.out.println(size);

        // For loops
        for (int i = 0; i < size; i++){
            System.out.println(colors.get(i));
        }

        // For each loops
        for (String color: colors){
            System.out.println(color);
        }

        // Sort dynamic array
        Collections.sort(colors);

        System.out.println(colors);

        // Create a LinkedList
        LinkedList<String> fruits = new LinkedList<String>();

        // Add values
        fruits.add("Apple");
        fruits.add("Orange");
        fruits.add("Banana");

        // Add to front of linkedlist
        fruits.addFirst("Strawberry");

        // Add to end of linkedlist
        fruits.addLast("Watermelon");

        // Add at specific position
        fruits.add(2, "Cherry");

        // Remove from front of linkedlist
        fruits.removeFirst();

        System.out.println(fruits);
    }
}