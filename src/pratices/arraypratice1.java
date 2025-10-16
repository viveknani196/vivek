package pratices;

public class arraypratice1 {
public static void main(String[] args) {
	int[] arr= {1,6,0,-3,-2};
	int positive=0;
	int negative=0;
	int zeros=0;
	for(int i=0;i<arr.length;i++) {
		if(arr[i]>0) {
			positive++;
			
		}
		else if(arr[i]<0) {
			negative++;
			
		}
		else if(arr[i]==0) {
			zeros++;
		}
	}
	System.out.println("positive numbers:"+positive);
	System.out.println("negative numbers:"+negative);
	System.out.println("zeros:"+zeros);
	
}
}
