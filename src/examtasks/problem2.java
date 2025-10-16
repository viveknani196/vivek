package examtasks;
import java.util.Arrays;
public class problem2 {
    public static void main(String[] args) {	
    	int[] a = {7,0,9,5,0,9,9,4,5,2};
		int sum =0;
		Arrays.sort(a);
		System.out.println("sorted elements:");
		for(int i=0;i<a.length;i++) {
			System.out.println( a[i]);
		}
		
		System.out.println("even position sum:");
		for(int i=0;i<a.length;i=i+2) {
			sum+=a[i];
			System.out.println(sum);
			}
		}

	}

