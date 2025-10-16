//1. Class and Object — Simple Attributes and Methods
//Create a class called Student with attributes: name, rollNo, and marks.
//Write methods setData() to initialize these attributes, and displayData() to print them neatly.

package oopstask;
public class students {
	private String name;
	private int rollno;
	private int marks;
	public String getName() {
		return name;
	}
	public int getRollno() {
		return rollno;
	}
	public int getMarks() {
		return marks;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setRollno(int rollno) {
		this.rollno = rollno;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
//	method for setdata
	public void setData(String name, int rollno, int marks) {
		setName(name);
		setRollno(rollno);
	setMarks(marks);
	}
	//method for display data
	public String displayData() {
		return getName() +" " +getRollno()+" " + getMarks();
	}
	public static void main(String[] args) {
		students sd = new students();
		sd.setData("vivek", 5038, 550);
		System.out.println(sd.getName());
		System.out.println(sd.getRollno());
		System.out.println(sd.getMarks());
	}
	
 	
}