package collectionsframeworks;
import java.util.LinkedHashSet;
public class linkedhashset {
	public static void main(String[] args) {
		LinkedHashSet<String> fruits=new LinkedHashSet<>();
		fruits.add("apple");
		fruits.add("banana");
		fruits.add("carrot");
		fruits.add("apple");
		fruits.add("grapes");
		System.out.println(fruits);
        System.out.println(fruits.contains("carrot"));
        System.out.println("fruits size:"+fruits.size());
        fruits.remove("banana");
        System.out.println(fruits);
        System.out.println(fruits.isEmpty());
        
       }
   }
