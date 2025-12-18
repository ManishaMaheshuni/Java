package box21;

class Father{
	
	void land() {
		System.out.println("100 Acre");
	}
}

class Satyam extends Father{
	     //1 inherited method is present
}

public class HumSathSathHai {
  public static void main(String[] args) {
	System.out.println("Main Start");
	
	Satyam s1 = new Satyam();
	s1.land(); //100 Acre
	
	System.out.println("Main End");
}
}
