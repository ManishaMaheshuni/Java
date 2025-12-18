package box31;
     //After Overriding equals()
class Moto{
	
	String colour;
	int price;
	
	public Moto(String colour, int price) {
		this.colour = colour;
		this.price = price;
	}
	
	@Override     //Object obj = new Moto("Red", 20); //Upcasting
	public boolean equals(Object obj) {
		Moto m = (Moto)obj;  //downcasting
		return  this.price==m.price;
	}
	
//	@Override     //Object obj = new Moto("Red", 20); //Upcasting
//	public boolean equals(Object k1) {
//		Moto m = (Moto)k1;  //downcasting
//		return  this.colour.equals(m.colour);
//	}
}

public class Zinga {
  public static void main(String[] args) {
	
	  Moto m1 = new Moto("Red", 18);
	  Moto m2 = new Moto("Blue", 18);
	  
	  System.out.println(m1.equals(m2)); //true
	  
	  System.out.println("-----------");
	  System.out.println(m1==m2); //false
	  // == will always compare address,
	     //and address of two object will never be same
	  
}
}
