package box16;

public class Bala {
	
   static {   //static block 1
	   System.out.println("Sachi joined Qspiders...");
   }
	
   static {  //static block 2
	   System.out.println("Vedant is Very happy...");
   }
	
	
  public static void main(String[] args) {
	System.out.println("1..Main start");
	
	
	System.out.println("2..Main End");
  }
  
  static { //static block 3
	   System.out.println("Sachi got Placed..");
  }
  
  static { //static block 4
	   System.out.println("Vedant became Devdas..");
 }
  
}
