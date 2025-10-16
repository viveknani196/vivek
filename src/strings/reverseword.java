package strings;
public class reverseword {
	public static void main(String[] args) {
		String s = "virat kohli vivek";
		  String result = "";
            String[] words = s.split(" ");
            for (int i = 0; i < words.length; i++) {  // each word one by one
               String word = words[i];
	            String rw = ""; 

		       for (int j = word.length() - 1; j >= 0; j--) {   // Reverse the characters in the word
		           rw += word.charAt(j);
		            }

		          result =result + rw + " ";     // Add reversed word to result
		        }
              System.out.println("Output: " + result);
		    }
   }


