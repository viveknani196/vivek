package examtasks;
public class problem9 {
public static void main(String[] args) {
	        int[] arr = {2, 3, 7, 8, 10};
	        int start = 2;
	        int end = 10;
	        for (int i = start; i <= end; i++) {
	            int count = 0;
	            for (int j = 0; j < arr.length; j++) {
	                if (arr[j] == i) {
	                    count++;
	                }
	            }
	            if (count == 0) {
	                System.out.print(i + " ");
	            }
	        }
	    }
	}

