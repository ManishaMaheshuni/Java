package box19Access;
    //Inside Same Class 
public class Kantara {
	                 //non-static global var
	   public int a = 100;  //Public access
	protected int b = 200;  //protected access
	          int c = 300;  //default access
	  private int d = 400;   //private
	
	  //non-static methods
	public void test1() {   
		System.out.println("1..Public access method");
	}
	
	protected void test2() {   
		System.out.println("2..protected access method");
	}
	
	       void test3() {   
		System.out.println("3..Pkg-level access method");
	}
	       
	  private  void test4() {   
	   		System.out.println("4..private access method");
	   	}      
		
  public static void main(String[] args) {
	System.out.println("Kantara Start");
	
	Kantara k1 = new Kantara(); //Object
	System.out.println(k1.a);
	System.out.println(k1.b);
	System.out.println(k1.c);
	System.out.println(k1.d);
	
	k1.test1();
	k1.test2();
	k1.test3();
	k1.test4();	
	System.out.println("Kantara End");
}
}
