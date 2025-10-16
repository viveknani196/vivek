//Problem:
//This code throws an exception at runtime. Find what’s wrong.
//class Car {
//    String model;
//}
//
//public class CarTest {
//    public static void main(String[] args) {
//        Car c = null;
//        System.out.println(c.model);
//    }
//}
//Hint:
//•	The object c is declared but not initialized.
//•	Accessing a member through a null reference causes an exception

package examtasks;


	class Car {
	    String model;
	}

	public class snippet7 {
	    public static void main(String[] args) {
	        Car c = new Car();            
	        c.model = "Tesla";          
	        System.out.println(c.model);  
	    }
	}


