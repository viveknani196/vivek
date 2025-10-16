package collectionsframeworks;
import java.util.*;
public class sets {
 public static void main(String[] args) {
	        Set<String> hashSet = new HashSet<>();
	        hashSet.add("vivek");
	        hashSet.add("nani");
	        hashSet.add("vivek"); 

	        System.out.println("HashSet: " + hashSet);

	        Set<String> linkedSet = new LinkedHashSet<>();
	        linkedSet.add("vivek");
	        linkedSet.add("nani");
	        linkedSet.add("honey");

	        System.out.println("LinkedHashSet: " + linkedSet); 

	        Set<String> treeSet = new TreeSet<>();
	        treeSet.add("vivek");
	        treeSet.add("nani");
	        treeSet.add("honey");

	        System.out.println("TreeSet: " + treeSet);
	    }
	}


