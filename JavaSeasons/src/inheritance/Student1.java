package inheritance;

public class Student1 extends Student{

	int Class;
	String Schoolname;
	
	
	public void  getMyClass() {
		System.out.println("My class is " +Class);
		
	}
	public void setMyClass(int class1) {
		this.Class = class1;
	}
	public  void getmySchoolname() {
		System.out.println("my schoolname is " +Schoolname);
	}
	public void setMySchoolname(String schoolname) {
		Schoolname = schoolname;
	}
	
	@Override
	public void getStudentDetails() {
		System.out.println("***********************************************");
		System.out.println("my name is "+name  +" My age is " +age );
		System.out.println("*********************************************");
	}

	
	
}
