package exampra;

public class pnz {
	public static void main(String[] args) {
		int[] arr= {1,-1,0,2,-3};
		int positive=0;
		int negative=0;
		int zeroes=0;
		for(int i=0;i<arr.length;i++) {
			
		
		if(arr[i]>0) {
			positive++;
			
		}
		if(arr[i]<0) {
			negative++;
		}
		if(arr[i]==0) {
			zeroes++;
		}
		}
		System.out.println(positive);
		System.out.println(negative);
		System.out.println(zeroes);
	}
	
}
