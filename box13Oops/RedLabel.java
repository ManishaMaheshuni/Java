package box13Oops;

public class RedLabel {
	
	static String colour = "Red";  //static global var
	      int price = 150;      //non-static global var 
	      
	public static void drink() { //static method
		 System.out.println("Drinking Whiskey");
	 }
  
	public void dance() {  //non-static method
		 System.out.println("Break dance..");
	 }
	 
	public static void main(String[] args) {
		System.out.println("Main start");
		
		int num = 10; //local var
		
		System.out.println("Main End");
	}
}
