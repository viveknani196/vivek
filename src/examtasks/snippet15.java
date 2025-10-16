//Problem:
//The following code is supposed to sort the list in ascending order but gives the wrong output. Find the mistake.
//import java.util.ArrayList;
//import java.util.Collections;
//
//public class SortList {
//    public static void main(String[] args) {
//        ArrayList<Integer> list = new ArrayList<>();
//        list.add(10);
//        list.add(5);
//        list.add(20);
//
//        Collections.sort(list, Collections.reverseOrder());
//        System.out.println(list);
//    }
//}
//Hint:
//•	The code uses reverseOrder() which sorts in descending order.
//•	Check whether you want ascending or descending order.

package examtasks;
import java.util.ArrayList;
import java.util.Collections;
public class snippet15 {

	    public static void main(String[] args) {
	        ArrayList<Integer> list = new ArrayList<>();
	        list.add(10);
	        list.add(5);
	        list.add(20);

	        Collections.sort(list);  //  ascending order
	        System.out.println(list);
	    }
	}


