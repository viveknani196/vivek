
public class methods {
	static int amount=200000;
public static void bank() {
	System.out.println("welcome to our bank");
}
public static void sai(int mny) {
	amount = amount + mny;
	System.out.println("sai" +"= " + amount);
}
public static int getAmount() {
	return amount;
}
public static void setAmount(int amount) {
	methods.amount = amount;
}
public static void dinesh(int amount) {
	System.out.println("dinesh");
}
public static void venky(int amount) {
	System.out.println("venky");
}
	public static void main(String[] args) {
		bank();
		sai(0);
		dinesh(200000);
		venky(200000);

	}

}
