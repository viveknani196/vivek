package oopstask;

public class manager extends employee1 {
      String department;
	
	public void setDepartment(String department) {
		this.department=department;
	}

	public void displayData() {
		System.out.println(name);
    	System.out.println(salary);
    	System.out.println(department);
	}


	public static void main(String[] args) {
		manager m = new manager();
		m.setData("vivek", 40000);
		m.setDepartment("java");
		m.displayData();
	}
	}

