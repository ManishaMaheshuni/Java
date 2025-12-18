package box20A;
  
import box19Access.Kantara;  //import 
   //diff class , diff package

public class Shiddat {
  public static void main(String[] args) {
	System.out.println("Shiddat start");
	
	Kantara r1 = new Kantara();
	System.out.println(r1.a);
//	System.out.println(r1.b); //CTE
//	System.out.println(r1.c); //CTE
//	System.out.println(r1.d); //CTE
	
	r1.test1();  //public
//	r1.test2(); //CTE
//	r1.test3(); //CTE
//	r1.test4(); //CTE
	
	System.out.println("Shiddat End");
}
}
