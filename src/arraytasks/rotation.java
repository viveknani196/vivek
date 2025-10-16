package arraytasks;

public class rotation {
	public static void main(String[] args) {
		int a[] = {1,2,3,4,5};
        for(int r=0; r<5; r++) {	
        	int temp = a[a.length-1];
        for (int i = a.length - 1; i > 0; i--) {
        	//int temp = a[a.length-1];
             a[i] = a[i - 1];
             //a[0]=temp;    
         }
           a[0]=temp; 
        for(int j=0;j<a.length;j++) {
        	System.out.print(a[j]);
        }
        System.out.println();
        }
	}
}
