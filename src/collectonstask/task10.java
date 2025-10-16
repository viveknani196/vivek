package collectonstask;
import java.util.LinkedList;
public class task10 {
	public static void main(String[] args) {
		 LinkedList<Integer> list = new LinkedList<>();
	        list.add(1);
	        list.add(2);
	        list.add(3);
	        list.add(4);
	        list.add(5);
	        System.out.println( list);
	        int k = 2; 
	        for (int i = 0; i < k; i++) {
	            // Remove last element and add it to the front
	            int last = list.removeLast();
	            list.addFirst(last);
	}
	        System.out.println(list);
	}
	}

