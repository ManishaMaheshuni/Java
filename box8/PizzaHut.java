package box8;

public class PizzaHut {
	
	//4  with return type with parameter method
	public static double area(double rad) {
		double res = 3.142*rad*rad;	
		return res;
	}
	
  public static void main(String[] args) {
	System.out.println("Main start");
	
	System.out.println(area(5));
	
		double ans = area(8);
		System.out.println("Area is "+ans);
		
		if(ans>0 && ans<=70) {
			System.out.println("Small Pizza");
		}else if(ans>70 && ans<=180) {
			System.out.println("Medium Size Pizza");
		}else if(ans>180){
			System.out.println("Large Pizza");
		}else {
			System.out.println("Invaild Input");
		}	
	System.out.println("Main End");
	  
}
}
