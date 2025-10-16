package exampra;

public class simpleccal {
	public static void main(String[] args) {
		int a=10;
		int b=20;
		char ch='/';
		int result;
		if(ch=='+') {
			result=a+b;
			System.out.println("result:"+ result);
			
		}
		else if(ch=='-') {
			result=a-b;
			System.out.println("result:"+result);
			}
		else if(ch=='*') {
			result=a*b;
			System.out.println("result:"+result);
		}
		else {
			System.out.println("Invalid operator");
		}
	}

}
