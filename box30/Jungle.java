package box30;

public class Jungle {
	
	public static void mogli() throws InterruptedException,ArithmeticException{		
		for(int i=1; i<=10; i++) {
			System.out.println(i);	
				Thread.sleep(300);
		}
	}
  
	public static void main(String[] args) {
		System.out.println("Jungle start");
		
		try {
			mogli();
		} catch (InterruptedException e) {
		System.out.println("Handled..");
		}
	   			
		System.out.println("Jungle End");
	}
}
