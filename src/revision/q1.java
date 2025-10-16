package revision;
public class q1 {
	public static void main(String[] args) {
		String s="madam";
		int c=0;
		for(int i=0;i<s.length();i++) {
			c=0;
			for(int j=0;j<s.length();j++) {
			     if(s.charAt(i)==s.charAt(j)) {
			    	 c++;
				 }
			}
			     if(c==1) {
			    	 System.out.println(s.charAt(i));
			     
			}
		}
	}
}
