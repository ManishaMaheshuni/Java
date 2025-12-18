package box22;

class Pitaji{
	
	void house() {
		System.out.println("A Big Bangalow..");
	}
	
	void gold() {
		System.out.println("10Kg Gold...");
	}
}

class Yash extends Pitaji{
	
	void study() {
		System.out.println("studing...");
	}
}

class Kirti extends Pitaji{
	
	void dance() {
		System.out.println("Lavni dancer..");
	}
}

public class Anupama {
  public static void main(String[] args) {
	
	  Yash y1 = new Yash();
	  y1.house();
	  y1.gold();
	  y1.study();
	  
	  System.out.println("-------");
	  
	  Kirti k1 = new Kirti();
	  k1.house();
	  k1.gold();
	  k1.dance();
}
}
