package arraytasks;

public class reversenumber {
	public static void main(String[] args) {
		int[] ar = {1,2,3,4,5};
		for(int a=1;a<=ar.length;a++) {  //for loop for length of array
		System.out.print(a);  //print for array
		}
		System.out.println();
		for(int i=ar.length-1;i>=0;i--) {   //for loop for reverse array
			System.out.print(ar[i]);   //print for reverse array
		}
		
	}

}
