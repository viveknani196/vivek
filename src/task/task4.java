package task;

 public class task4 {
	public static void main(String[] args) {

	String a="1010"; 
	String b="1011";                     //8421=10
	int num=Integer.parseInt(a,2);      //1010 
	int num1=Integer.parseInt(b,2);     //1011=11
	int sum = num+num1; //10+11=21                        8421
	String binarysum=Integer.toBinaryString(sum);   //10101
	System.out.println(binarysum);

}
} 