package box28;

interface Coolie{
	public static final int a =50; 
	
	public abstract void fight(); //public abstract
	
	static void jump() {
		System.out.println("Skipping..");
	}
	
	default void run() {
      System.out.println("default method..");		
	}
}

public class EkThaCoder {
   public static void main(String[] args) {
	
}
}
