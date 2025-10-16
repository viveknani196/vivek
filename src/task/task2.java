package task;
import java.util.Scanner;

public class task2 {
public static void main(String[] args) {
	int[] nums= {1,2,3,0,7,9};
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter target number:"); 
	   int target=sc.nextInt();	
	  String s="";
	for(int i=0;i<nums.length;i++) {
		
	   if(target==nums[i]) {
		   s="true";
		  break;
	   }
	   else {
		   s="false";
	   }
	}

	  System.out.println(s);	
}
}