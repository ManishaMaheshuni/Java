package box8;

public class Prasad {
	
	 static void chotu(int a, int b) {
		System.out.println("Chotu start");
		int ans = a+b;
		System.out.println("Sum is : "+ans);
		System.out.println("Chotu End");
	}
	
    public static void main(String[] args) {
		System.out.println("Main start");
		
		chotu(18,46); 
		System.out.println("------");
		chotu(15,22);
		System.out.println("-- -- --- --");
	    chotu(150,250);
		
		System.out.println("Main End");
	}
}
