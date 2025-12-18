package box8;

public class Tadoba {
	
	public static void tiger() {
		System.out.println("Tiger shroff");
		 
		tiger();
		
		System.out.println("Jackie Shroff");
	}
  
	public static void main(String[] args) {
		System.out.println("Main start");
		
		tiger();
		
		//StackOverflowError  Recursive Method call
		System.out.println("Main End");
	}
}
