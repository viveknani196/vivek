package collectionsframeworks;
import java.util.HashSet;
import java.util.Iterator;
public class hashset {
	public static void main(String[] args) {
	        HashSet<String> set = new HashSet<>();
	        set.add("Apple");
	        set.add("Banana");
	        set.add("Mango");
	        System.out.println(set);
	        System.out.println("contains apple in set: "+set.contains("Apple")); 
	        System.out.println("Size: " + set.size());  
	        Iterator<String> it = set.iterator();
	        while (it.hasNext()) {
	            System.out.println(it.next());
	        }
	        set.remove("Banana");
	        System.out.println("After removing banana:"+set);
	        set.clear();

	        System.out.println("set is empty: " + set.isEmpty()); 
	   }
	}   
       