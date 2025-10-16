//4. Method Overloading
//Create class Adder with two overloaded methods add():
//•	one adds two integers,
//•	the other adds three integers.
//Test both in main.
package oopstask;

public class overloadingadder {
  public int add(int a ,int b) { //method for calling two intergers
	  return a+b;
	  }
  
  public int add(int a , int b, int c) { //method for calling for three integers 
	  return a+b+c;
  }
  public static void main(String[] args) {
	  overloadingadder adder = new overloadingadder();
	  int sum = adder.add(10, 20);
	  int sum1 = adder.add(10, 20, 30);
	  System.out.println("add two integers: " +sum);
	  System.out.println("add three integers: " +sum1);
  }
}
