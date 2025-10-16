package arraytasks;

public class transposematrix {
public static void main(String[] args) {
	int[][] matrix = {{1, 2, 3},
			          {4, 5, 6}};
                      
		for(int i = 0; i < matrix[0].length; i++) {          // i < number of columns;		
		 for(int j = 0; j < matrix.length; j++) {         // j < number of rows
		        System.out.print(matrix[j][i] + " ");       
		    }
		 System.out.println();
		}
		 
}
}

