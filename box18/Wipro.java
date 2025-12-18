package box18;

public class Wipro {
   public static void main(String[] args) {
	System.out.println("Wipro start");
	
	Employee e1 = new Employee("Dinesh", 85000);
	Employee e2 = new Employee("Surendra", 12000);
	Employee e3 = new Employee("Vivek",90000);
	Employee e4 = new Employee("Devendra", 92000);
	Employee e5 = new Employee("Sufiyan", 100000);
	
//	e2.empid=502; //CTE
//	e3.empid=501; //CTE
	//final variable cannot be reinitialized
	//e4.empid=503; //final error
	
	e1.details();
	e2.details();
	e3.details();
	e4.details();
	e5.details();
	
	System.out.println("Wipro End");	   
}
}
