//Create an ArrayList<String> of fruits: ["Mango", "Banana", "Apple", "Orange"].
//•	Sort the list in ascending order using Collections.sort().
//•	Sort the list in descending order using a Comparator (lambda expression).
package collectonstask;
import java.util.ArrayList;
import java.util.Collections;

public class task5 {
public static void main(String[] args) {
	ArrayList<String> fruits = new ArrayList<>();
	fruits.add("Mango");
	fruits.add("Banana");
	fruits.add("Apple");
	fruits.add("Orange");
	Collections.sort(fruits);
	System.out.println(fruits);
	for(int i=fruits.size()-1; i>=0;i--) {
		System.out.print(fruits.get(i) +",");  //orange mango banana apple
	}	
}
}
