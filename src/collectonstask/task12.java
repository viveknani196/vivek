//•	Create an ArrayList<String> with colors: ["Red","Blue","Green","Red","Yellow"].
//•	Remove all occurrences of "Red" using Iterator.
//•	Print the list after removal.
package collectonstask;
import java.util.ArrayList;
import java.util.Iterator;
public class task12 {
	 public static void main(String[] args) {
	        // Step 1: Create the ArrayList with colors
	        ArrayList<String> colors = new ArrayList<>();
	        colors.add("Red");
	        colors.add("Blue");
	        colors.add("Green");
	        colors.add("Red");
	        colors.add("Yellow");

	        // Print original list
	        System.out.println("Original list: " + colors);
	        Iterator<String> iterator = colors.iterator();
	        while (iterator.hasNext()) {
	            String color = iterator.next();
	            if (color.equals("Red")) {
	                iterator.remove();
	            }
	        }
	        System.out.println(colors);
}
}