//Problem:
//This code throws an exception when run. Find what’s wrong.
//import java.util.ArrayList;
//
//public class ListIndex {
//    public static void main(String[] args) {
//        ArrayList<String> list = new ArrayList<>();
//        list.add("Apple");
//        list.add("Banana");
//        System.out.println(list.get(2));
//    }
//}
//Hint:
//•	List indices start from 0.
//•	Ensure the index exists before accessing it.

package examtasks;
import java.util.ArrayList;
public class snippet5 {
	 public static void main(String[] args) {
	        ArrayList<String> list = new ArrayList<>();
	        list.add("Apple");
	        list.add("Banana");

	        if (list.size() > 2) {
	            System.out.println(list.get(2));
	        } else {
	            System.out.println("Index 2 is out of bounds!");
	        }
	    }
	}

