//roblem:
//The code doesn’t compile because of how the list is initialized. Identify the mistake.
//import java.util.ArrayList;
//
//public class ListInit {
//    public static void main(String[] args) {
//        ArrayList<String> list = ArrayList<>();
//        list.add("One");
//        list.add("Two");
//        System.out.println(list);
//    }
//}
//Hint:
//•	You need to use the new keyword when creating an instance.
//•	Generic type arguments should be included with angle brackets.

package examtasks;
import java.util.ArrayList;
public class snippet14 {
	public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();  
	        list.add("One");
	        list.add("Two");
	        System.out.println(list);
	    }
	}


