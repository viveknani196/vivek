package collectionsframeworks;
import java.util.ArrayList;
public class arraylistmethods {
	public static void main(String[] args) {
        ArrayList<String> animals = new ArrayList<>();
         // Add elements
        animals.add("Cat");                   // Adds "Cat" at the end
        animals.add("Dog");
        animals.add("Elephant");
        animals.add(1, "Rabbit");             // Adds "Rabbit" at index 1

        System.out.println("Animals: " + animals);   // [Cat, Rabbit, Dog, Elephant]

        // Get element at index 2
        String animalAt2 = animals.get(2);
        System.out.println("Animal at index 2: " + animalAt2);  // Dog

        // Set element at index 3
        animals.set(3, "Lion");                        // Replaces "Elephant" with "Lion"
        System.out.println("After set: " + animals);  // [Cat, Rabbit, Dog, Lion]

        // Remove element by index
        animals.remove(1);                    // Removes "Rabbit"
        System.out.println("After remove by index: " + animals); // [Cat, Dog, Lion]

        // Remove element by value
        animals.remove("Dog");
        System.out.println("After remove by value: " + animals); // [Cat, Lion]

        // Check if list contains "Cat"
        boolean hasCat = animals.contains("Cat");
        System.out.println("Contains 'Cat'? " + hasCat); // true

        // Get index of "Lion"
        int lionIndex = animals.indexOf("Lion");
        System.out.println("Index of 'Lion': " + lionIndex); // 1

        // Size of the list
        int size = animals.size();
        System.out.println("Size of list: " + size); // 2

        // Check if list is empty
        boolean empty = animals.isEmpty();
        System.out.println("Is list empty? " + empty); // false

        // Clear the list
        animals.clear();
        System.out.println("After clear, is list empty? " + animals.isEmpty()); // true
    }
}
