//3. Inheritance 
//Create a base class Employee with name and salary attributes, and method setData() to initialize them.
//Create subclass Manager adding department attribute and setDepartment() method.
//Write display() in Manager to print all data.

package oopstask;
 public class employee1 {
	 String name;
    int salary; 	
   // method for initialize set data
    public void setData(String name ,int salary) {
    	this.name = name;
    	this.salary = salary;
    }
}

//class manager extends employee1{
//      String department;
//	
//	public void setDepartment(String department) {
//		this.department=department;
//	}
//
//	public void displayData() {
//		System.out.println(name);
//    	System.out.println(salary);
//    	System.out.println(department);
//	}
//
//
//	public static void main(String[] args) {
//		manager m = new manager();
//		m.setData("vivek", 40000);
//		m.setDepartment("java");
//		m.displayData();
//	}
//	}
