package exampra;

public class manipulation {
	public static void main(String[] args) {
		int number=2345;
		if(number>999 && number<=9999) {
		   int first=number/1000;
		   int second=(number/100)%10;
		   int third=(number/10)%10;
		   int last=number%10;
		   int sum=first+last;
		   int dif=second-third;
		   int mul=sum*dif;
		   System.out.println(mul);
		}
	
	}

}
