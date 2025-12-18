package box8;

public class Dominos {
	                      //formal argument ex: r
	public static void area(double r) {
		System.out.println("area() start");
		double res = 3.142*r*r;
		System.out.println("Area of Pizza is "+res);
		System.out.println("area() End");
	}
	
	
  public static void main(String[] args) {
	System.out.println("Main start");
	
	area(5);   //actual parameter/argument Ex: 5, 3.6
	area(3.6);
	area(10);
	area(7.5);
	
	System.out.println("Main End");
}
}
