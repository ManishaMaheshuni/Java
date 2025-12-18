package box17;

public class RollsRoyce {

	String colour;  //non-static global variables
	int speed;
	double mil;
	
	//constructor
	 RollsRoyce(String colour, int speed, double mil) {
		 System.out.println("Inside RR constructor");
		this.colour = colour;
		this.speed = speed;
		this.mil = mil;
	}
	 
	 void details() {  //non-static method
		 System.out.println("Car Colour is "+colour
				 +" Speed is "+speed+" Milage is "+mil);
	 }
	
}
