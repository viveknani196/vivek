//Use a Vector<Integer> to store roll numbers of students.
//•	Add 5 roll numbers.
//•	Insert a new roll number at index 1.
//•	Remove one roll number.
//•	Print roll numbers using an Iterator.
package collectonstask;
import java.util.Iterator;
import java.util.Vector;

public class task3 {
public static void main(String[] args) {
	Vector<Integer> sdrollnum = new Vector<>();
	sdrollnum.add(5038);
	sdrollnum.add(5034);
	sdrollnum.add(5029);
	sdrollnum.add(5099);
	sdrollnum.add(5027);
	System.out.println(sdrollnum);
	sdrollnum.add(1,5035);
	System.out.println(sdrollnum);
	sdrollnum.remove(3);
	  Iterator<Integer> iterator = sdrollnum.iterator();
      while (iterator.hasNext()) {
          System.out.print(iterator.next() + ",");
      }
}
}
