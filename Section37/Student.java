package Section37;

public class Student {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		store the data of 5 students
		StudentDetails stu1=new StudentDetails();
		stu1.name="vartika";
		stu1.marks=70;
		stu1.id=2;
		StudentDetails stu2=new StudentDetails();
		stu2.name="ankit";
		stu2.marks=50;
		stu2.id=5;
		StudentDetails stu3=new StudentDetails();
		stu3.name="garv";
		stu3.marks=45;
		stu3.id=3;
		
//		System.out.println(stu1.marks+" "+stu1.name+" "+stu1.id);
		System.out.println(stu1);
		System.out.println(stu2);
		
//		StudentDetails stu4=new StudentDetails();
//		System.out.println(stu4.marks+" "+stu4.name+" "+stu4.id);
		
	}

}

class StudentDetails{
	
//	instance variable
	float marks;
	String name;
	int id;
	
}