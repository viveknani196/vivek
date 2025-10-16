//Problem 1 – NullPointerException in List
//Problem:
//The following code is supposed to add names to a list and print them. But it throws an exception when you run it. Find what’s missing.
//import java.util.ArrayList;
//
//public class NullList {
//    public static void main(String[] args) {
//        ArrayList<String> names = null;
//        names.add("Alice");
//        System.out.println(names);
//    }
//}
//Hint:
//•	The list is declared but not initialized.
//•	Before using a list, you need to create an object for it
//


package examtasks;
import java.util.ArrayList;
public class snippet1 {
	public static void main(String[] args) {
		
 ArrayList<String> names = new ArrayList<>(); //error in this line
  names.add("Alice");
System.out.println(names);
	}
}

