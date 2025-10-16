//Problem:
//The following code is supposed to remove all even numbers from the list. But it throws an exception when run. Find the mistake.
//import java.util.ArrayList;
//
//public class ListModify {
//    public static void main(String[] args) {
//        ArrayList<Integer> numbers = new ArrayList<>();
//        numbers.add(2);
//        numbers.add(4);
//        numbers.add(5);
//        numbers.add(6);
//
//        for (Integer num : numbers) {
//            if (num % 2 == 0) {
//                numbers.remove(num);
//            }
//        }
//
//        System.out.println(numbers);
//    }
//}
//Hint:
//•	You cannot modify a list while iterating over it using a for-each loop.
//•	Use an iterator or loop in reverse


package examtasks;
import java.util.ArrayList;
import java.util.Iterator;
public class snippet8 {
	    public static void main(String[] args) {
	        ArrayList<Integer> numbers = new ArrayList<>();
	        numbers.add(2);
	        numbers.add(4);
	        numbers.add(5);
	        numbers.add(6);

	        Iterator<Integer> it = numbers.iterator();
	        while (it.hasNext()) {
	            Integer num = it.next();
	            if (num % 2 == 0) {
	                it.remove();  
	            }
	        }

	        System.out.println(numbers);  
	    }
	}
 
