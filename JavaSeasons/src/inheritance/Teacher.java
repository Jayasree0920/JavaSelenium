package inheritance;

public class Teacher {
	
	public static void main(String[] args) {
		
//		Student S1 = new Student();
		Student1 S1 = new Student1();
		S1.getStudentDetails();
		S1.setStudentDetails("jaya", 25);
		S1.getStudentDetails();
		
		S1.setMyClass(10);
		S1.setMySchoolname("Adams Public School");
		S1.getMyClass();
		S1.setMySchoolname("jayas");
		S1.getmySchoolname();
	}

}
