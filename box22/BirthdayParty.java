package box22;

class Roshan{
	
	void love() {
		
	}
	
	void party() {
		System.out.println("Taj Hotel..");
	}
}


class Kaustaubh{
	
   void love() {
		
	}
	
	void party() {
		System.out.println("Oberoi Hotel..");
	}
}

class Sonu extends Roshan{
	
}

public class BirthdayParty {
  public static void main(String[] args) {
	System.out.println("B start");
	  Sonu s1 = new Sonu();
	  s1.party();
	  System.out.println("B End");
}
}
