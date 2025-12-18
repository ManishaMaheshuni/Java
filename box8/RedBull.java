package box8;

public class RedBull {
  
	// 1 without return type without parameter method
	public static void dolly() {
		int i = 75;
		int j = 30;
		System.out.println(i+j);
	}
	
	
	public static void main(String[] args) {
		System.out.println("Main start");
		
		dolly();
		dolly();
		dolly();
		
		System.out.println("Main End");
	}
}
