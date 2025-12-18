package box18;

public class Employee {
   
	     String name;  //non-static global var
	final String empid;
	     double sal;
	private static int randomnum = 600;  
	
	//constructor
	public Employee(String name, double sal) {
		this.name = name;
		this.empid = "2025WIPD"+ randomnum++;
		this.sal = sal;
	}
	
     void details() {  //non-static method
      System.out.println("Employee Name is "+name
    		  +"  EMPID :"+empid+" Salary is "+sal);	 
     }
}
