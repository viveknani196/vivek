package examtasks;
public class problem4 {
	public static void main(String[] args) {
		int[] a= {1,2,4,6,3,7,8};
		int n=8;
		int sum= n * (n + 1) / 2;
		int totalsum=0;
		int missingnumber=0;
		for(int i=0;i<a.length;i++) {
			totalsum+=a[i];
			missingnumber=sum-totalsum;
		}
		System.out.println(missingnumber);
	}

}
