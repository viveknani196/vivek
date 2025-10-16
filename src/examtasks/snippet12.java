//Problem:
//The following code removes elements but throws an exception at runtime. Find the problem.
//import java.util.ArrayList;
//
//public class RemoveTest {
//    public static void main(String[] args) {
//        ArrayList<String> list = new ArrayList<>();
//        list.add("A");
//        list.add("B");
//        list.add("C");
//        
//        for (int i = 0; i < list.size(); i++) {
//            list.remove(i);
//        }
//        
//        System.out.println(list);
//    }
//}
//Hint:
//•	Removing elements while iterating in the forward direction changes the list size.
//•	Be careful with index shifting after removal

package examtasks;
import java.util.ArrayList;
public class snippet12 {
	
	    public static void main(String[] args) {
	        ArrayList<String> list = new ArrayList<>();
	        list.add("A");
	        list.add("B");
	        list.add("C");
	        
	        for (int i = list.size() - 1; i >= 0; i--) {
	            list.remove(i); 
	        }
	        
	        System.out.println(list);  // Output: []
	    }
	}


