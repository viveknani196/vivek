package revision;

public class oops {
	//only method rules no logic
	//no body
	//implements
	//mutliple inheritance possible
	//public all methods
	//cannot create object directly
	 
	 
	 
	/*interface vehicle {
		void start();
	}
	class car implements vehicle {
		public void start() {
			System.out.println("a");
			
		}
	}
	 
	       vehicle v = new car();
//			v.start();*/
	 
	 
	//abstraction
	//abstract method with no body
	//concrete method with body
	//extends uses
	//abstract class name = base class onlyy
	/*abstract class a{
		abstract void sound();
		void s() {
			System.out.println("a");
		}
		
		
	}
	class b extends a{
		void sound() {
			System.out.println("b");
			
		}
		
	}          	a x = new b();
//			x.s();
//			x.sound();*/
	 
	//method overriding or run time
	//same method name same parameters
	//must be in sub class
	//public
	//no static final private
	//parent refernce child object
	/*class a{
		void s () {
			System.out.println("c");
		}
		
	}
	class b extends a {
		void s() {
			System.out.println("d");
		}
	}      a r = new b();
//			r.s();
			*/
	 
	 
	 
	 
	//method  overloading
	//same method name and diiferent parameters
	//jvm decides which method to call at compile time
	 
	/*class  a{
		int add(int a, int b) {
			return a + b;
		}
		 double add (double d, double e, double f) {
			return d + e+ f;
			
		}
	}*/
	 
	 
	 
	//encapsulation
	 
	// variables and methods in to a single logical unit  and restricting direct access
	// private variables -- direct access not allowed
	// data hiding
	// public getter and setters
	// set store the value  void
	// get  take the value out
	 
	/*class student {
		int age;
	 
		public int getAge() {
			return age;
		}
	 
		public void setAge(int age) {
			this.age = age;
		}
		
	}*/
	 
	 
	 
	//constructors
	//
	//constructor is a special method which as the same name as the class name but has no return type
			class student {
		String name;
		int age;
		student() {
			name = "a";
			age = 2;
			
		}
		student(String  n,int a) {
			name =n;
			age = a;
			
			
		}
		void display()
		{
			System.out.println(name);
			System.out.println(age);
		}
		
	}
	 
	 
	 
	class interfaces {
	 
		public static void main(String[] args) {
			// TODO Auto-generated method stub
//			vehicle v = new car();
//			v.start();
	 
		}}}
