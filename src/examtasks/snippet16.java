
//Problem:
//The code is supposed to perform a binary search but doesn’t find the element. Identify the issue.
//import java.util.ArrayList;
//import java.util.Collections;
//
//public class SearchList {
//    public static void main(String[] args) {
//        ArrayList<Integer> list = new ArrayList<>();
//        list.add(30);
//        list.add(10);
//        list.add(20);
//
//        int index = Collections.binarySearch(list, 20);
//        System.out.println(index);
//    }
//}
//Hint:
//•	Binary search works only on sorted lists.
//•	Sort the list before performing the search.


package examtasks;
import java.util.ArrayList;
import java.util.Collections;

public class snippet16 {

	
	    public static void main(String[] args) {
	        ArrayList<Integer> list = new ArrayList<>();
	        list.add(30);
	        list.add(10);
	        list.add(20);

	        Collections.sort(list);  //  Sort the list before searching

	        int index = Collections.binarySearch(list, 20);
	        System.out.println(index);  //  Will now return a valid index
	    }
	}


