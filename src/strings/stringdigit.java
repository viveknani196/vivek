package strings;

public class stringdigit {
	
	    public static void main(String[] args) {
	    
	   String text = "abc123xyz45";
	   String n ="";

	  for (int i = 0; i < text.length(); i++) {         // each character in the text
              
	     char c = text.charAt(i);
	     if (c >= '0' && c <= '9') {
         n = n + c;  // Add it to the result
	     }
	     }

	      System.out.println("Output: " + n);
	    	
	    	}

}