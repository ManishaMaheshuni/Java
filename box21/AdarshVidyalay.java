package box21;

public class AdarshVidyalay {
   public static void main(String[] args) {
	System.out.println("School start ");
	
	Student  s1 = new Student("Vijay",21,95.5);
//	System.out.println(s1.name); //CTE
//	System.out.println(s1.rollno); //CTE
//	System.out.println(s1.per);  //CTE //private
	
	System.out.println(s1.getName());
	System.out.println(s1.getRollno());
	
	//s1.name="Yo Yo Vijay"; //CTE
	s1.setName("Yo Yo Vijay");
	System.out.println(s1.getName());
	
	System.out.println("-----------");
	
	Student s2 = new Student("Hrushikesh",17,69.3);
	System.out.println(s2.getName());
	System.out.println(s2.getRollno());
	System.out.println(s2.getPer());
	
	s2.setName("Gauraii");
	System.out.println(s2.getName());
	
	System.out.println("School End");
 }
}
