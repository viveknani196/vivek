package exampra;

public class daigonal {
public static void main(String[] args) {
	int n=3;
	int[][] arr= {{1,2,3},
			      {4,5,6},
			      {7,8,9}};
	
	for(int i=0;i<arr.length;i++) {
		for(int j=0;j<arr.length;j++) {
			
		}
	}
	int primary=0;
	int secondary=0;
	for(int i=0;i<n;i++) {
	primary+=arr[i][i];
	secondary+=arr[i][n-1-i];
	}
	System.out.println("primary sum: "+primary);
	System.out.println("secondary sum: "+secondary);
	}
}

