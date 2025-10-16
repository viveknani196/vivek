package pratices;
public class arraypair {
	public static void main(String[] args) {
		int[] arr= {1,3,4,6,5};
	   int target=9;
	   for(int i=0;i<arr.length;i++) {
	       for(int j=0;j<arr.length;j++) {
	    	   if(arr[i]+arr[j]==target) {
	    		   System.out.println(arr[i]+","+arr[j]);
	    		   
	    	   }
	       }
	   }
	}
}
