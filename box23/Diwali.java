package box23;

class Person{
	
	String name;
	int age ;
	char gen;
	
	public Person(String name, int age, char gen) {
		this.name = name;
		this.age = age;
		this.gen = gen;
	}	
}

class Student extends Person {
	
	int rollno;
	double per;
	String college;
	
	public Student(String name, int age, char gen, int rollno, double per, String college) {
		super(name, age, gen);
		this.rollno = rollno;
		this.per = per;
		this.college = college;
	}		
}

class Employee extends Person{
	
	int empid;
	double sal;
	String design;
	
	public Employee(String name, int age, char gen, int empid, double sal, String design) {
		super(name, age, gen);
		this.empid = empid;
		this.sal = sal;
		this.design = design;
	}		
}
public class Diwali {
  public static void main(String[] args) {
	System.out.println("Diwali start");
	
	Student s1 = new Student("Roshan",21,'M',50,91.54,"AmritCollege");
	
	System.out.println("------------");
	
	Employee e1 = new Employee("Devesh",21,'M',500,85000,"SDE");
	
	System.out.println("Diwali End");
}
}
