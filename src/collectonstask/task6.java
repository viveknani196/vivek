//1.	Create an ArrayList<Integer> of numbers: 10, 30, 20, 50, 40.
//2.	Sort the list.
//3.	Use Collections.binarySearch() to find the position of 30.
//4.	Print the result.
package collectonstask;
import java.util.ArrayList;
import java.util.Collections;

public class task6 {
public static void main(String[] args) {
	ArrayList<Integer> numbers =new ArrayList<>();
	numbers.add(10);
	numbers.add(30);
	numbers.add(20);
	numbers.add(50);
	numbers.add(40);
	Collections.sort(numbers);
	System.out.println(numbers);
	int position =Collections.binarySearch(numbers,30);
System.out.println("position of 30 is in: " + position  );
}
}
