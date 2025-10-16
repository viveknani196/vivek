// Static Keyword Use
//Create class Counter with static variable count.
//Increment count in constructor.
//Create multiple objects and print the count after all are created.
package oopstask;
public class counter {
	
	    static int count = 0;  
	     counter() {
	        count++;   // Increment when object is created
	    }
	 
	class count {
	 public static void main(String[] args) {
			    counter c1 = new counter();
		        counter c2 = new counter();
		        counter c3 =new counter();
		        counter c4 = new counter();
	 
		        System.out.println("Total objects created: " + count);
	 }
	}
	}
	 

