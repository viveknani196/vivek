//7. Abstract Class and Method
//Create abstract class Vehicle with abstract method run().
//Implement class Bike extending Vehicle, implementing run().
package oopstask;
abstract class vehicle {
	abstract void run();  
	}
	 
	 class Bike extends vehicle {
	     void run() {
	        System.out.println("Bike is running");
	    }
	}
	class abstraction {
	 
		public static void main(String[] args) {
		       Bike b = new Bike();  
		        b.run();           
		    }
		}


