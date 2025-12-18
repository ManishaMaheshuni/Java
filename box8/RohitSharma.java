package box8;

public class RohitSharma {
	
	public static double avg(double a, double b ,
			     double c, double d, double e) 
	{	
		return (a+b+c+d+e)/5;
	}
	
  
	public static void main(String[] args) {
		System.out.println("Main start");
		
		double ans = avg(264,0,50,90,0);
		System.out.println("Average score is "+ans);
		
		if(ans>0 && ans<=40) {
			System.out.println("Normal Player");
		}else if(ans>40 && ans<=80) {
			System.out.println("Averge Player Vada Pav");
		}else if(ans>80) {
			System.out.println("Shana Player...");
		}
		
		System.out.println("Main End");
	}
}
