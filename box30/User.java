package box30;

class Battery{
	
	int x = 40;
	
	void  capacity() {
		System.out.println("5000 MAH Battery");
	}
}

class Mobile {
	
  static Battery b1 = new Battery(); //Object
	
	int p= 110;
	
	void games() {
		System.out.println("BGMI, Candy Crush..");
	}
}  

public class User {
  public static void main(String[] args) {
	
	  Mobile m1 = new Mobile();
	  System.out.println(m1.p);
	  m1.games();
	  System.out.println(m1.b1.x);
	  m1.b1.capacity();
	  
	  Mobile.b1.capacity();
	  
	  System.out.println();
	  
}
}
