package task;
public class task3 {
	public static void main(String[] args) {
		int[][] arr= {{1,1,1},
				      {1,0,1},
				      {1,1,1}};
		int a=0;
		int b=0;
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				if(arr[i][j]==0) {
					a=i;
					b=j;
				}
			}
		}
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				if(i==a || j==b) {   
					arr[i][j]=0;	
				}
			}
		}
			for(int i=0;i<arr.length;i++) {
				for(int j=0;j<arr.length;j++) {
			System.out.print(arr[i][j]+" ");
			}
	System.out.println();
	 }	
	}
}
