//Problem:
//The following code throws a compilation error. Find what’s missing.
//class Vehicle {
//    String type;
//    
//    Vehicle(String type) {
//        this.type = type;
//    }
//}
//
//class Car extends Vehicle {
//    int wheels;
//    
//    Car(int wheels) {
//        this.wheels = wheels;
//    }
//}
//
//public class TestVehicle {
//    public static void main(String[] args) {
//        Car car = new Car(4);
//        System.out.println(car.type + " " + car.wheels);
//    }
//}
//Hint:


package examtasks;
class Vehicle {
    String type;
    
    Vehicle(String type) {
        this.type = type;
    }
}

class bike extends Vehicle {
    int wheels;
    
    bike(String type, int wheels) {
        super(type);                 
        this.wheels = wheels;
    }
}
	public class snippet13 {
	    public static void main(String[] args) {
	        bike Bike = new bike("Benz", 4);
	        System.out.println(Bike.type + " " + Bike.wheels);
	    }
	}
	

