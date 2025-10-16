package arraytasks;
import java.util.Scanner;

public class starpyramid {
public static void main(String[] args) {
//	Scanner sc = new Scanner(System.in);
//	System.out.println("enter the number");
//	int n = sc.nextInt();
	 int n=3; 
//	for(int i=1;i<=n;i++) {
//		for(int sp=1;sp<=n-i;sp++) {    //for loop for spaces
//			System.out.print(" ");
//		}
//			for(int st=1;st<=i;st++) { // for loop for stars
//				System.out.print("*"+" ");
//			}
//			System.out.println();
//			
    for(int i=n;i>=1;i--) {
    	for(int sp=1;sp<=n-i;sp++) {
    		System.out.print(" ");
    	}
    	for(int st=1;st<=i;st++) {
    		System.out.print("*");
    	
    	}
    	System.out.println();
		}
	}
}

