package pratices;

public class arraydaigonal { 
	public static void main(String[] args) {
		int n=3;
		int[][] a= {{1,2,3},
				    {4,5,6},
				    {7,8,9}};
         for(int i=0;i<a.length;i++) {
        	 for(int j=0; j<a.length;j++) {
        		 //System.out.println(a[i][j]);
        		 
        	 }
         }
        	 int primary=0;
        	 int secondary=0;
        for(int i=0;i<n;i++) {
        	primary+=a[i][i];
        	secondary+=a[i][n-1-i];
        }
         System.out.println("primary sum:"+primary);
         System.out.println("secondary sum:"+secondary);
		}
		
	}


