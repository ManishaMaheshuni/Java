package box22;

class Father{
	
	private void ghar() {
		System.out.println("Bada Ghar..");
	}
}

class Kaustubh extends Father{
	
	void drink() {
		System.out.println("Gin Peena..");
	}
}

public class Chakli {
   public static void main(String[] args) {
	System.out.println("Main start");
	
	Kaustubh k1 = new Kaustubh();
	 //k1.ghar(); //private non-static method will not be inherited
	k1.drink();

	System.out.println("Main End");
}
}
