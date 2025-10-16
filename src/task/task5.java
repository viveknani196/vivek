package task;

import java.util.Arrays;

public class task5 {

	public static void main(String[] args) {
	        int[] digit = {1,2,3};
	        int num = 0;
	        for (int i = 0; i < digit.length; i++) {
	            num = num * 10 + digit[i];     
	        }
	        num=num+1; 
	       
	        String s = Integer.toString(num);       
	        for (int i = 0; i < s.length(); i++) { 
	        digit[i] = s.charAt(i) - '0';            
	       }
	        System.out.println(Arrays.toString(digit));    
	    }
	}
