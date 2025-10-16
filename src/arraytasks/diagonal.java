package arraytasks;
import java.util.Scanner;
public class diagonal {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the array elements:");
		int n = sc.nextInt();
		int a[][] = new int[n][n];
		for (int i = 0; i<n; i++) {
			for(int j =0;j<n;j++) {
			System.out.println("enter array elements" );
			a[i][j] = sc.nextInt();
			
		}
		}
		int primarySum = 0;
        int secondarySum = 0;
 
        for (int i = 0; i < n; i++) {	
            primarySum += a[i][i];
            secondarySum += a[i][n - 1 - i];
        }
        System.out.println("Primary diagional: " + primarySum);
        System.out.println("Secondary  diagional: " + secondarySum);
        
        }
	
 }
