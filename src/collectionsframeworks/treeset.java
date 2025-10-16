package collectionsframeworks;
import java.util.TreeSet;
public class treeset {
	    public static void main(String[] args) {
	        TreeSet<Integer> set = new TreeSet<>();
            set.add(40);
	        set.add(10);
	        set.add(30);
	        set.add(20);

	        System.out.println("TreeSet: " + set);   // Sorted: 10, 20, 30, 40

	        System.out.println("First: " + set.first());   // 10
	        System.out.println("Last: " + set.last());        // 40
	        System.out.println("Lower than 30: " + set.lower(30));  // 20
	        System.out.println("Descending Set: " + set.descendingSet());  //40, 30, 20, 10
	    }
	}