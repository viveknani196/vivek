
//2. Constructor Usage and Overloading
//Define class Rectangle with attributes length and widthy.
//Write a default constructor initializing length and width to 1, and a parameterized constructor to set custom values.
//Add method area() to return the area of the rectangle.


package oopstask;

public class rectangle {
	public rectangle(int length,int width) {
		int area = length*width;
	  System.out.println(area);  
	}
	public static void main(String[] args) {
		rectangle r =new rectangle(3,5);
	}
	}
	
