package arraytasks;
public class arraydaigonal {
public static void main(String[] args) {
	int n=3;
	int[][] arr = {{1,2,3}, 
		           {4,5,6},
	               {7,8,9}};
	for(int i=0;i<arr.length;i++) {
		for(int j=0; j<arr.length;j++) {
			
		}
	}
	int primarysum=0;
	int secondarysum =0;
	int total=0;
	for(int i=0; i<n; i++) {
		primarysum +=arr[i][i];
		secondarysum += arr[i][n-1-i];
		total=primarysum+secondarysum;	
	}
	System.out.println("primarysum = " + primarysum);
	System.out.println("secondarysum = "+ secondarysum);
	System.out.println("Total:"+total);
	
}
}
