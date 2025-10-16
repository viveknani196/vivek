
//•	Create two ArrayList<String>: list1 = ["A", "B", "C"], list2 = ["1", "2", "3", "4"].
//•	Merge them alternately into a new list: ["A","1","B","2","C","3","4"].
//•	Print the merged list.
package collectonstask;
import java.util.ArrayList;
public class task9 {
	 public static void main(String[] args) {
	    
	        ArrayList<String> list1 = new ArrayList<>();
	        list1.add("A");
	        list1.add("B");
	        list1.add("C");
	        list1.add("D");
	        
	        ArrayList<String> list2 = new ArrayList<>();
	        list2.add("1");
	        list2.add("2");
	        list2.add("3");
	        list2.add("4");
	        ArrayList<String> mergedList = new ArrayList<>();

	        int size1 = list1.size();
	        int size2 = list2.size();
	        for (int i = 0; i < size1 || i < size2; i++) {
	            if (i < size1) {
	                mergedList.add(list1.get(i));
	            }
	            if (i < size2) {
	                mergedList.add(list2.get(i)); 
	            }
	        }

	        System.out.println( mergedList); 
	 }
}

