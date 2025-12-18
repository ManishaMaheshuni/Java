package box28;

interface Roshan {	
	void love();   //public abstract 
	void party();	
}

interface Kaustubh {	
	void love();   //public abstract 
	void party();	
}

interface Yadav{
	void party();
	void love();
}

class Niket{
	
}

class Sonu extends Niket implements Roshan ,Kaustubh,Yadav{

	@Override
	public void love() {
		System.out.println("Sonu controlling both people love");
	}

	@Override
	public void party() {
		System.out.println("Sonu managing Both party");
	}
}



public class Birthday {
  public static void main(String[] args) {
	
	  Kaustubh  k1 = new Sonu(); //Upcasting
	  k1.party();
	  k1.love();
	  
	  System.out.println("---------");
	  
	  Roshan r1 = new Sonu(); //Upcasting
	  r1.party();
	  r1.love();
	  
	  Niket n1 = new Sonu();
	//  Yadav y1 = new Yadav();
}
}
