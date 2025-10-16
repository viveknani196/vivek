//1.	Create a Student class with name and marks.
//2.	Store at least 5 students in an ArrayList.
//3.	Print the list before sorting.
//4.	Sort students by:
//	Marks in ascending order.
//	Name in alphabetical order.
//5.	Print the list after each sort.

package collectonstask;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

 class student{
		String name;
		int marks;
		float age;
		double roll;
		char gen;
public student(String name, int marks,float age,double roll,char gen){
			this.name=name;
			this.marks=marks;
		    this.age=age;
			this.roll=roll;
			this.gen=gen;
		}
		public String toString() {
    return name +"-"+ " marks: " + marks+ "; age:"+ age +"; rollno:"+ roll+ "; gender:"+gen;
		}
	 }
public class task7 {

public static void main(String[] args) {
	ArrayList<student> sd=new ArrayList<>();
     sd.add(new student("vivek", 70,22,5038,'m'));
     sd.add(new student("swamy", 60,25,5039,'m'));
     sd.add(new student("dinesh", 28,20,5046,'m'));
     sd.add(new student("harika",30,19,5026,'f'));
     sd.add(new student("anuvardhan", 75,26,5023,'m'));
     sd.add(new student("harish", 34,28,5045,'m'));
     sd.add(new student("honey",65,22,5034,'f'));
     sd.add(new student("sukanya",57,26,5048,'f'));
     sd.add(new student("sai",36,27,5067,'m'));
     sd.add(new student("venky",29,23,5027,'m'));
     System.out.println("Original list:");
     System.out.println(sd);
     System.out.println();
  System.out.println("Passed students:");
     System.out.println("+-----------------------------------------------------+");
     for (int i = 0; i < sd.size(); i++) {
         student p = sd.get(i);
          if (p.marks > 35) {        	  
        	  System.out.println(p); 
         }         
         }
     System.out.println("+-----------------------------------------------------+");
     System.out.println();
     System.out.println("Failed students:");
     System.out.println("+-----------------------------------------------------+");
     for (int i = 0; i < sd.size(); i++) {
         student f = sd.get(i);
          if (f.marks <= 35) {
        	  System.out.println(String.format("| %-51s |", f)); 
         }
         }
     System.out.println("+-----------------------------------------------------+");
     System.out.println();
     int ma=0,f=0;

     System.out.println("Male students:");
     System.out.println("+-----------------------------------------------------+");
     for(int i=0;i<sd.size();i++) {
    	 student m=sd.get(i);
    	 if(m.gen=='m') {
    		 ma++;
    		 System.out.println(m);
    	 }
     }
     
     System.out.println("male count: "+ma);
     System.out.println("+-----------------------------------------------------+");
     System.out.println();
     System.out.println("Female students:");
     System.out.println("+-----------------------------------------------------+");
         for(int i=0;i<sd.size();i++) {
    	 student fe=sd.get(i);
    	 if(fe.gen=='f') {
    		 f++;
    		 System.out.println(fe);
    		 
    	 }
     }
         System.out.println("female count: "+f);
         System.out.println("+-----------------------------------------------------+");
        System.out.println();
     
    Collections.sort(sd, new Comparator<student>() {
         public int compare(student s1, student s2) {
             return s1.marks - s2.marks;  
         }
     });
     System.out.println("after sorting marks in ascending order:");
     System.out.println(sd);
     System.out.println();
  Collections.sort(sd, new Comparator<student>() {
    	    public int compare(student s1, student s2) {
    	        return s1.name.compareTo(s2.name);
    	    }
    	});
    	System.out.println("after sorting by name:");
    	System.out.println(sd);
    	
    	 Collections.sort(sd, new Comparator<student>() {
             public int compare(student s1, student s2) {
                 return (int)(s1.roll - s2.roll);  
             }
         });
         System.out.println("after sorting marks in ascending order:");
         System.out.println(sd);
}
}