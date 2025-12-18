package box26GenSp;

public class Election {
   public static void main(String[] args) {
	
	   Person p1 = new Person("Champakchacha",65,'M');
	   Person p2 = new Person("Madhavi",40,'F');
	   
	   Student s1 = new Student("Vivek",22,'M',53,90.30,"SPDC");
	   Employee e1 = new Employee("Devendra",22,'M',800,135000,"SDE");
	   
	   Government g1 = new Government();
	  
	   //generalization
	   g1.aadhaarCard(new Person("Champakchacha",65,'M'));
	   g1.aadhaarCard(p1);
	   g1.aadhaarCard(p2);
	   g1.aadhaarCard(s1);
	   //or
	   g1.aadhaarCard(new Student("Vivek",22,'M',53,8.03,"SPDC"));
	   g1.aadhaarCard(e1);
	   
	   System.out.println("-------");
	   //Specilalization
	   
	   g1.scholarShip(s1);
  //	   g1.scholarShip(p1);  //CTE
  //	   g1.scholarShip(e1); //CTE
	   
	   System.out.println("----------");
//	   g1.taxPayment(p1);
//	   g1.taxPayment(s1);
	   g1.taxPayment(e1);
	   
	   p1.info();
	   e1.info();
	   s1.info();
}
}
