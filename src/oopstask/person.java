//Use of this Keyword
//Create class Person with attribute name.
//Use constructor parameter named name and this.name to assign it.
//Print name using a display() method.
package oopstask;

public class person {
	    String name;
	    person(String name) {  // Constructor with parameter 'name'
	        this.name = name;  // 'this.name' refers to the instance variable
	    }
	 
	    void display() {
	        System.out.println("Name: " + name);
	    }
	   class thiskeyword {
	 	public static void main(String[] args) {
				   person p = new person("vivek");
		        p.display();  
	 	}
	 }
	}
	 
	 

