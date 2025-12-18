package box26GenSp;

public class Student extends Person {
   
	int roll;
	double per;
	String college;
	
	
	public Student(String name, int age, char gen, int roll, double per, String college) {
		super(name, age, gen);
		this.roll = roll;
		this.per = per;
		this.college = college;
	}
	
	@Override
	void info() {
		System.out.println("Student name is "+name+" Age is "+age
				+" Gender is "+gen+" Roll no is "+roll+" Percentage "+per
				+" College name "+college);
	}
	
}
