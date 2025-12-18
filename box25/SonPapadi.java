package box25;

class Father{
	
	void land() {
		System.out.println("100 Acre Land");
	}
}

class Devandra extends Father{
	
	void chamdi() {
		System.out.println("Chamdigiri..");
	}
}

public class SonPapadi {
  public static void main(String[] args) {
	
	  Father f1 = new Devandra(); //Upcasting
	  f1.land();
	 // f1.chamdi(); //sub class properties are hidden
	 
	  System.out.println("-------");
	  
	  Devandra d1 = (Devandra)f1; //Downcasting
	  d1.land();
	  d1.chamdi();
}
}
