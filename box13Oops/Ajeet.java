package box13Oops;

class Anjali{
	
	static String s = "Anju";  //static global var
	static  int n = 143;   //static global var
	
	static void love() {  //static method
		System.out.println("Ashiquie ...");
	}
}

public class Ajeet {
   public static void main(String[] args) {
	System.out.println("Main start");
	
	System.out.println(Anjali.s);
	System.out.println(Anjali.n);
	
	Anjali.love();
	
	System.out.println("Main End");
}
}
