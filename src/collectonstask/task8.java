//Create an ArrayList<String> of 5 colors.
//•	Traverse the list forward using ListIterator.
//•	While traversing, if you find "Red", replace it with "Maroon" and add "Pink" after it.
//•	Traverse backward and remove "Blue" if it exists.
//•	Print the list at the end.
package collectonstask;
import java.util.ArrayList;
import java.util.ListIterator;
public class task8 {
	public static void main(String[] args) {
		ArrayList<String> colors = new ArrayList<>();
		colors.add("Red");
		colors.add("Green");
		colors.add("Blue");
		colors.add("Yellow");
		colors.add("Orange");
		 ListIterator<String> iterator = colors.listIterator();
	        while (iterator.hasNext()) {
	            String color = iterator.next();
	            if (color.equalsIgnoreCase("Red")) {
	                iterator.set("Maroon");   // Replace "Red" with "Maroon"
	                iterator.add("Pink");    // Add "Pink" after "Maroon"
	            }
	        }
	        System.out.println(colors);
	        while (iterator.hasPrevious()) {
	            String color = iterator.previous();
	            if (color.equalsIgnoreCase("Blue")) {
	                iterator.remove();
	            }
	        }
	        System.out.println( colors);
	}

}
