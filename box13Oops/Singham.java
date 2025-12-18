package box13Oops;

//diff class same source file
class Simba{
	
   static int i = 20; //static global var
   
  public static void fight() { //static method
	   System.out.println("Gun Fight");
   }
}

public class Singham {
	//same class same source file
	static String s = "Kareena";
	
	public static void dance() {
		System.out.println("Fevicol se..");
	}
   
	public static void main(String[] args) {
		System.out.println("Singham start");
		System.out.println(Simba.i);
		Simba.fight();
		System.out.println("----------");
		
		System.out.println(s);
		dance(); 
		//static members can be accessed-
		 // -directly if it is present in same class
		System.out.println("----------");
		
		System.out.println(Golmaal.m);
		Golmaal.ungliTod();
		System.out.println("Singham End");
	}
}
