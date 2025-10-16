//Create a Shopping Cart using LinkedList<String>.
//•	Add items at the beginning and end of the list.
//•	Remove the first and last items.
//•	Print the first and last items without removing them.
//•	Finally, print the list after each operation.

package collectonstask;
import java.util.LinkedList;
import pratice.sysout;

public class task2 {
public static void main(String[] args) {
	LinkedList<String> cart = new LinkedList<>();
	  cart.add("Apples");
	  cart.add("banana");
	  cart.addFirst("milk");
	  cart.addLast("curd");
	  System.out.println(cart);
	  System.out.println("First item: "+cart.getFirst());
	  System.out.println("last item: "+cart.getLast());
	  cart.removeFirst();
	  cart.removeLast();
	  System.out.println("After removing first and last items:" +cart);  //apples banana
	  
	  
}
}
