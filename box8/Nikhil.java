package box8;

public class Nikhil {
  
	public static void cube(double a) {
		System.out.println("Cube is "+(a*a*a));
	}
	
	public static void main(String[] args) {
		System.out.println("Main start");
		
		cube(5);
		cube(4);
		cube(3);
		cube(2.5);
		cube(0.5);
		
		System.out.println("Main End");
	}
}
