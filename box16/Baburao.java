package box16;

public class Baburao {
	
	static String name;  //static global variable
	static int cost;    
	
	static {  //static block 1
		name ="Raju";
		cost = 150;
	}
	
	static {  //static block 2
		name ="KacharaSeth";
		cost = 250;
	}
   
	
	public static void main(String[] args) {
		System.out.println("Main start");
		
		System.out.println(name); //LakshmiChitFund
		System.out.println(cost); //2
		
		System.out.println("Main End");
	}
	
	static {  //static block 3
		name ="LakshmiChitFund";
		cost = 2;
	}
}
