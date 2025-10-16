package examtasks;
    public class problem3 {
	    public static void main(String[] args) {
	        String s = "aaabbc";
	        int count = 1;
	        for (int i = 1; i <= s.length(); i++) {
	            if (i < s.length() && s.charAt(i) == s.charAt(i - 1)) {
	                count++;
	            } 
	            else {
	            	
	                System.out.print(count);
	                System.out.print(s.charAt(i - 1));
	                System.out.print("&");

	                count = 1;  // count reset
	              }
	           }
	        }
	    }