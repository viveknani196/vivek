//Problem:
//The code tries to find the index of a value but always prints -1. Find the issue.
//import java.util.ArrayList;
//
//public class IndexOfTest {
//    public static void main(String[] args) {
//        ArrayList<String> list = new ArrayList<>();
//        list.add("Apple");
//        list.add("Banana");
//        list.add("Cherry");
//
//        int index = list.indexOf("banana");
//        System.out.println(index);
//    }
//}
//Hint:
//•	indexOf() checks for exact matches including case sensitivity.
//•	Ensure that the searched string matches the case in the list.

package examtasks;
import java.util.ArrayList;
public class snippet17 {
    public static void main(String[] args) {
	        ArrayList<String> list = new ArrayList<>();
	        list.add("Apple");
	        list.add("Banana");
	        list.add("Cherry");

	        int index = list.indexOf("Banana");  
	        System.out.println(index);           //  1
	    }
	}

