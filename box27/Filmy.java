package box27;

 class DDLJ{  // concrete class
	
	void dance() {  //concrete method
		System.out.println("Lavni");
	}
	
	//abstract void jump(); //CTE //abstract method	
}
 
 abstract class Conjurring {   //abstract class
	 
	 void swim() {  //concrete method 
		 System.out.println("Freestyle swimming..");
	 }
	 
	 abstract void jump();  //abstract method
 }
 
public class Filmy {
  public static void main(String[] args) {
	
	  DDLJ d1 = new DDLJ();  //concrete class object
	  //Conjurring c1 = new Conjurring(); //CTE
	       //we cannot create Object of Abstract class
}
}
