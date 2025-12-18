package box31;

class Bheem{
	
	String colour;

	public Bheem(String colour) {
		this.colour = colour;
	} 		
}

public class Kirmada {
	
  public static void main(String[] args) {
	System.out.println("Main start");
	
	Bheem b1 = new Bheem("Orange"); //non-String Object
	System.out.println(b1); //box31.Bheem@6f539caf
	
	System.out.println("------");
	
	String s1 = new String("Sahil"); //String Object
	System.out.println(s1);  //Sahil
	/*toString() should have returned string representation 
of the Object(address) but in String class it is Overridden to 
return the data 
*/	
	System.out.println("Main End");
}
}
