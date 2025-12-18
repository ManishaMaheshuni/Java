package box23;

public class Deepawali {
	              //same class static method overloading
	static void food() {    //static methods 
		System.out.println("Chakli...");
	}
	
	static void food(int a) {
		System.out.println("Chivda");
	}
	
	static void food(char a) {
		System.out.println("SankarPali");
	}
	
	static void food(boolean i) {
		System.out.println("Ladoo");
	}
	
	static void food(int x, int y , double z) {
		System.out.println("Karanji");
	}
	
	static void food(int i, double j , int k) {
		System.out.println("Shev");
	}
	
  public static void main(String[] args) {
	System.out.println("Deep Start");
	
	Deepawali.food(); //Chakli..
	//static members of same class can be accessed directly
	         food(20); //Chivda
	         food('Z');   //SankarPali
	         food(50, 7.5, 45);  //Shev
	         food(true); //Ladoo
	
	System.out.println("Deep End");
}
}
