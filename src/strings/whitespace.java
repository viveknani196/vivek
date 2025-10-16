package strings;
import java.util.Scanner;
public class whitespace {
	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter a string:");
//		String s = sc.nextLine();
		String s="hello wold";
		for(int i = 0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(!Character.isWhitespace(ch)) {
				System.out.print(ch);
			}
		}



	}
}