package collectionsframeworks;
import java.util.HashMap;
public class hashmap {
	  public static void main(String[] args) {
	        HashMap<String, Integer> map = new HashMap<>();

	        map.put("apple", 10);
	        map.put("banana", 20);
	        map.put("orange", 30);

	        System.out.println("Apple count: " + map.get("apple")); 

	        map.remove("banana"); 

	       
	        for (String key : map.keySet()) {
	            System.out.println(key + " -> " + map.get(key));
	        }
	    }
	}


