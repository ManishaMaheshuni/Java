package box8;

public class Nachos {
	
	//2 without return type with parameter method
	public static void areaT(double b , double h) {
		System.out.println("Area is "+(0.5*b*h));
	}
	
  public static void main(String[] args) {
	System.out.println("Main start");
	
	areaT(5,7);
	areaT(3.5,9.3);
	
	System.out.println("Main End");
}
}
