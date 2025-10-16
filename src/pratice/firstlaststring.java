package pratice;
import java.util.Scanner;

public class firstlaststring {
    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        
//        System.out.println("Enter the name");
//        String str = scanner.nextLine();
        String st="vivek";
       // if(str.length() > 0) {
            char first = st.charAt(0);
            char last = st.charAt(st.length() - 1);

            System.out.println( "output:" + first + last);
       // } 
        
    }
    
}
