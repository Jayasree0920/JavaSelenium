package inheritance;

public class Student {
	
	String name;
	int age;
	
	public void setStudentDetails(String name, int age) {
		this.name=name;
		this.age=age;
		
	}
	
	public void getStudentDetails() {
		System.out.println("my name is "+name);
		System.out.println("my age is "+age);
	}

}
