package box23;

class Optimus{   //this() -->this calling statement
	
	Optimus(String s){
		this(4.5);
		System.out.println("A...1 String Parameter Constructor");
	}
	
	Optimus(int a , int b){
		this("Meta");
		System.out.println("B...2 int,int Parameter Constructor");
	}
	
	Optimus(double d){
		System.out.println("C..1 double constructor");
	}
}

public class Tesla {
    public static void main(String[] args) {
		System.out.println("Main start");
		
		Optimus o1 = new Optimus(50, 90);
		
		System.out.println("Main End");
	}
}
