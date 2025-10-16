//Problem:
//The code is supposed to keep the list sorted after every addition but doesn’t do that. Find the issue.
//import java.util.ArrayList;
//import java.util.Collections;
//
//public class SortedList {
//    public static void main(String[] args) {
//        ArrayList<Integer> list = new ArrayList<>();
//        
//        list.add(15);
//        list.add(10);
//        list.add(20);
//
//        System.out.println(list);
//    }
//}
//Hint:
//•	Adding elements doesn’t automatically sort the list.
//•	Sort the list after all additions or insert elements in order.
//

package examtasks;
import java.util.ArrayList;
import java.util.Collections;

public class snippet18 {
      public static void main(String[] args) {
	        ArrayList<Integer> list = new ArrayList<>();
	        
	        list.add(15);
	        list.add(10);
	        list.add(20);

	       Collections.sort(list);  //Sort the list

	        System.out.println(list);  // 10, 15, 20
	    }
	}


