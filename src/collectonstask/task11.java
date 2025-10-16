//•	Create an ArrayList<Integer> with random numbers [10, 40, 20, 50, 30].
//•	Find second largest number without sorting.
//•	Hint: Keep track of max and secondMax.
package collectonstask;
import java.util.ArrayList;
public class task11 {
	 public static void main(String[] args) {
	        ArrayList<Integer> numbers = new ArrayList<>();
	        numbers.add(10);
	        numbers.add(40);
	        numbers.add(20);
	        numbers.add(50);
	        numbers.add(30);
	        System.out.println(numbers);
	        int max = 0;
	        int secondMax = 0;
	        for (int i = 0; i < numbers.size(); i++) {
	            int num = numbers.get(i);

	            if (num > max) {
	                secondMax = max;
	                max = num;
	            } else if (num > secondMax && num != max) { 
	                secondMax = num;
	            }
	        }

	        System.out.println("Second largest number: " + secondMax);  
	 }
}
