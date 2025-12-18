package box24;

class Father{
	
	void building() {
		System.out.println("Bada Building");
	}
}

class Mukesh  extends Father{
	//yes We can Overload and Override at the same time
	@Override
	void building() {
		System.out.println("Mukesh Ka Bar");
	}
	
	void building(int a) {
		System.out.println("Mandap..");
	}
}

public class Lannister {
  public static void main(String[] args) {
	
	  Mukesh  m1 = new Mukesh();
	  m1.building(100); //Mandap..
	  m1.building(); //Mukesh Ka Bar
}
}
