 class student {
 private int age = 21;
 private String name = "vivek";
 private String company = "nexnora technologies";
public String getCompany() {
	return company;
}
public void setCompany(String company) {
	this.company = company;
}
public int getAge() {
	return age;
}
public void setAge() {
	this.age = age;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public static void main(String[] args) {
	student std = new student();
	System.out.println(std.name);
	System.out.println(std.age);
	System.out.println(std.company);
}
}
