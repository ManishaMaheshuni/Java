package box17;

public class MotorCars {
	
  public static void main(String[] args) {
	System.out.println("Motor start");
	
	  RollsRoyce r1 = new RollsRoyce("Pink",250,5); //Object 1
	  r1.details();
	  
	  System.out.println("---------");
	  
	  RollsRoyce r2 = new RollsRoyce("Black",160, 7);
	  r2.details();
	  
	  System.out.println("Motor start");
 }
}
