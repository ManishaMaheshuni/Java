package box30;

class Maharaja{
	int a = 500;
	
	void dance() {
		System.out.println("Lungi Dance..");
	}	
}

public class Maharani {
  public static void main(String[] args) {
	System.out.println("Main start");
	
	Maharaja m1 = null;
	    // m1 = new Maharaja();
	
	try {     
	 System.out.println(m1.a);
	 m1.dance();
	}catch(NullPointerException n1) {
		System.out.println("Kuch nahi hai Waha Pe..");
	}
	System.out.println("Main End");
}
}
