package box8;

public class Champu {
	
	public static void avg(double a, double b, double c) {
		System.out.println("avg() start");
		
		double res = (a+b+c)/3;
		System.out.println("Average is "+res);
		
		System.out.println("avg() End");
	}
	
	
  public static void main(String[] args) {
	System.out.println("Main start");
	
	avg(121,86,52);
	avg(3.6, 7.8 , 9.2);
	
	System.out.println("Main End");	  
}
}
