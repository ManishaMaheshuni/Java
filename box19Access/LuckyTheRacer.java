package box19Access;
 
//Diff class Same Package
public class LuckyTheRacer {
  public static void main(String[] args) {
	System.out.println("LuckyTheRacer start");
	
	Kantara m1 = new Kantara();
	System.out.println(m1.a);
	System.out.println(m1.b);
	System.out.println(m1.c);
	//System.out.println(m1.d); //CTE //private
	
	m1.test1();
	m1.test2();
	m1.test3();
	//m1.test4(); //CTE //private
	
	System.out.println("LuckyTheRacer End");
}
}
