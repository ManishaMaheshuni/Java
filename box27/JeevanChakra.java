package box27;

abstract class Swarg{   //abstract class
	
	 abstract void rambha(); //abstract method
	 abstract void urvashi();
	abstract void menka();
	
	void narad() {  //concrete method
		System.out.println("Narayaan Narayaan");
	}
}

 class Indra extends Swarg{

	@Override
	void urvashi() {
		System.out.println("Salsa");
	}

	@Override
	void menka() {
		System.out.println("Bhangra...");
	}	

	@Override
	void rambha() {
		System.out.println("Siddharth ke sath kathak.");
	}
}

public class JeevanChakra {
  public static void main(String[] args) {
	
	  Swarg s1 = new Indra(); //Upcasting
	  s1.rambha();
	  s1.menka();
	  s1.urvashi();
	  s1.narad();
	 
}
}
