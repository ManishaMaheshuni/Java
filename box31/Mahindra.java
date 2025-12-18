package box31;

//2  After Overriding toString()
class Thar{
	 
	String colour;
	int price;
	
	public Thar(String colour, int price) {
		this.colour = colour;
		this.price = price;
	}
	
	@Override
	public String toString() {
	 return "Thar colour is "+colour+" Price is "+price;	
	}		
}

public class Mahindra {
   public static void main(String[] args) {
	System.out.println("Mahindra start");
	
	Thar t1 = new Thar("Red", 19);
	System.out.println(t1);  //Thar colour is Red Price is 20
	System.out.println(t1.toString()); //Thar colour is Red Price is 20
	
	System.out.println("-----------");
	
	Thar t2 = new Thar("Black", 21);
	System.out.println(t2); //Thar colour is Black Price is 21
	System.out.println(t2.toString()); //Thar colour is Black Price is 21
	
	System.out.println("Mahindra End");
}
}
