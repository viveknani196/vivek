package strings;

import java.util.Scanner;
public class firstcapatical {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	String s =sc.nextLine();
	String r = "";                                    //for storing new string
	 String[] words = s.split(" ");
	 for (int i = 0; i < words.length; i++) {        //for Loop through each word
	  String word = words[i];
       if (word.length() > 0) {
	       char firstChar = Character.toUpperCase(word.charAt(0));
	      // String remaining = word.substring(1,word.length()-1).toLowerCase();
	     // char last = Character.toUpperCase(word.charAt(word.length()-1));
	    String remaining = word.substring(1).toLowerCase();
          r +=   firstChar + remaining + " ";
	            }
	        }

	        System.out.println(r);
	    }
}
	


